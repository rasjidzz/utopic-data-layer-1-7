create or replace procedure finalize_credit_application(
	p_application_id BIGINT,
	p_processed_by_user_id BIGINT
)
LANGUAGE plpgsql
AS $$
DECLARE 
    v_customer_id BIGINT;
    v_customer_name VARCHAR;
    v_customer_birth_date DATE;
	
    v_customer_age INT;
	v_customer_monthly_income NUMERIC;
	v_credit_status TEXT;

	v_loan_amount numeric;
	v_vehicle_price numeric;
	v_dp_amount numeric;
	v_monthly_installment numeric;
	v_tenor_months numeric;
	
	v_dbr numeric;
	v_income_score INTEGER;
	v_age_score INTEGER;
	v_loan_amount_score INTEGER;
	v_dbr_score INTEGER;
	v_raw_risk_score INTEGER;
 
	v_risk_level VARCHAR;
	v_application_loan_amount NUMERIC;

    v_stored_dbr_percentage NUMERIC(5, 2);
    v_decision_reason TEXT;
    v_risk_notes TEXT;
	
	v_risk_assessment_id BIGINT;
	v_audit_action text;
begin
    IF p_application_id IS NULL THEN
        RAISE EXCEPTION 'Application ID cannot be null'
            USING ERRCODE = '22004';
    END IF;

   IF p_processed_by_user_id IS NULL THEN
        RAISE EXCEPTION 'Processed by user ID cannot be null'
            USING ERRCODE = '22004';
    END IF;

	IF NOT EXISTS (
        SELECT 1
        FROM fifapp_credit_2.users
        WHERE id = p_processed_by_user_id
    ) THEN
        RAISE EXCEPTION 'Processed by user not found: %', p_processed_by_user_id
            USING ERRCODE = 'P0002';
    END IF;

	select 
		ca.customer_id,
		c.full_name,
		c.birth_date,
		c.monthly_income,
		ca.status,
		ca.vehicle_price,
		ca.dp_amount,
		ca.tenor_months,
		ca.loan_amount
	into
		v_customer_id,
		v_customer_name,
		v_customer_birth_date,
		v_customer_monthly_income,
		v_credit_status,
		v_vehicle_price,
		v_dp_amount,
		v_tenor_months,
		v_application_loan_amount
	from credit_applications ca 
	join customers c on ca.customer_id = c.id
	where ca.id = p_application_id;

	 IF EXISTS (
			SELECT 1
		    FROM fifapp_credit_2.risk_assessments
		    WHERE credit_application_id = p_application_id
		) THEN
			RAISE EXCEPTION 'Risk assessment already exists for application ID: %', p_application_id
			USING ERRCODE = '23505';
		END IF;

    IF v_customer_birth_date IS NULL THEN
        RAISE EXCEPTION 'Customer birth date cannot be null for application ID: %', p_application_id
            USING ERRCODE = '22004';
    END IF;    

	v_customer_age := EXTRACT(YEAR FROM AGE(v_customer_birth_date))::INT;

	v_loan_amount := calculate_loan_amount(v_vehicle_price, v_dp_amount);

	v_monthly_installment := calculate_monthly_installment (v_loan_amount, v_tenor_months);

	v_dbr := calculate_dbr(v_monthly_installment, v_customer_monthly_income);

	v_credit_status := determine_credit_status(v_dbr, v_customer_age, v_customer_monthly_income);

	v_income_score := CASE
		WHEN v_customer_monthly_income < 3000000 THEN 0
		WHEN v_customer_monthly_income < 5000000 THEN 60
		ELSE 100
		END;

	v_age_score := CASE
		WHEN v_customer_age < 21 THEN 0
		WHEN v_customer_age < 25 THEN 60
		ELSE 100
		END;

	v_loan_amount_score := CASE
		WHEN v_application_loan_amount <= (v_customer_monthly_income * 12) THEN 100
		WHEN v_application_loan_amount <= (v_customer_monthly_income * 36) THEN 60
		ELSE 30
		END;

	v_dbr_score := CASE
		WHEN v_dbr <= 35 THEN 100
		WHEN v_dbr <= 50 THEN 60
		ELSE 0
		END;

	v_raw_risk_score := ROUND(
		(v_income_score + v_age_score + v_loan_amount_score + v_dbr_score) / 4.0
	)::INTEGER;
 
	v_risk_level := CASE
		WHEN v_raw_risk_score >= 70 THEN 'LOW'
		WHEN v_raw_risk_score >= 45 THEN 'MEDIUM'
		ELSE 'HIGH'
		END;

    v_stored_dbr_percentage := LEAST(v_dbr, 999.99)::NUMERIC(5, 2);

    v_decision_reason := CASE
        WHEN v_customer_age < 21 THEN 'Rejected due to minimum age policy'
        WHEN v_customer_monthly_income < 3000000 THEN 'Rejected due to minimum salary policy'
        WHEN v_dbr <= 35 THEN 'Eligible based on age, salary, and DBR policy'
        WHEN v_dbr <= 50 THEN 'Needs analyst review due to DBR policy'
        ELSE 'Rejected due to DBR policy'
    END;

	   v_risk_notes := FORMAT(
        'Finalized by procedure. Monthly installment: %s, actual DBR: %s%%, stored DBR: %s%%.',
        v_monthly_installment,
        v_dbr,
        v_stored_dbr_percentage
    );
 
	
	RAISE NOTICE 'Customer Name : %', v_customer_name;
	raise notice 'Customer Age : %', v_customer_age;
	raise notice 'Customer Income : %', v_customer_monthly_income;
	raise notice 'Customer Loan Amount : %', v_loan_amount;

	RAISE NOTICE 'v_raw_risk_score: %', v_raw_risk_score;
	RAISE NOTICE 'v_risk_level: %', v_risk_level;

	INSERT INTO risk_assessments (
		credit_application_id,
		assessed_by,
		risk_score,
		risk_level,
		decision,
		income_score,
		age_score,
		loan_amount_score,
		dbr_score,
		dbr_percentage,
		notes,
		assessed_at,
		created_at,
		updated_at
	)
	VALUES (
	    p_application_id,
	    p_processed_by_user_id,
	    v_raw_risk_score,
	    v_risk_level,
	    v_credit_status,
	    v_income_score,
	    v_age_score,
	    v_loan_amount_score,
	    v_dbr_score,
	    v_dbr,
		v_risk_notes,
	    NOW(),
	    NOW(),
	    NOW()
	) returning id into v_risk_assessment_id;

	UPDATE fifapp_credit_2.credit_applications
    SET
        loan_amount = v_loan_amount,
        approved_amount = CASE WHEN v_credit_status = 'APPROVED' THEN v_loan_amount
            ELSE NULL
        END,
        status = v_credit_status,
        approved_at = CASE
            WHEN v_credit_status = 'APPROVED' THEN CURRENT_TIMESTAMP
            ELSE NULL
        END,
        rejected_at = CASE
            WHEN v_credit_status = 'REJECTED' THEN CURRENT_TIMESTAMP
            ELSE NULL
        END,
        manual_review_at = CASE
            WHEN v_credit_status = 'MANUAL_REVIEW' THEN CURRENT_TIMESTAMP
            ELSE NULL
        END,
        cancelled_at = NULL,
        decision_reason = v_decision_reason,
        updated_at = CURRENT_TIMESTAMP
    WHERE id = p_application_id;

	v_audit_action := CASE
        WHEN v_credit_status = 'APPROVED' THEN 'APPROVE'
        WHEN v_credit_status = 'REJECTED' THEN 'REJECT'
        ELSE 'UPDATE'
    END;

    INSERT INTO fifapp_credit.audit_logs (
        user_id,
        entity_name,
        entity_id,
        action,
        old_value,
        new_value,
        created_at
    )
    VALUES (
        p_processed_by_user_id,
        'credit_applications',
        p_application_id,
        v_audit_action,
        json_build_object(
            'status', v_old_status,
            'loan_amount', v_old_loan_amount
        )::TEXT,
        json_build_object(
            'status', v_credit_status,
            'loan_amount', v_loan_amount,
            'monthly_installment', v_monthly_installment,
            'dbr_percentage', v_dbr_percentage,
            'risk_assessment_id', v_risk_assessment_id
        )::TEXT,
        NOW()
    );
	
end;
$$;

call finalize_credit_application(1, 1);

--select ca.customer_id, ca.application_number, ca.status, c.birth_date, c.full_name, c.monthly_income
select 
	ca.customer_id,
	c.full_name,
	c.birth_date,
	c.monthly_income,
	ca.status 
from credit_applications ca 
join customers c on ca.customer_id = c.id
