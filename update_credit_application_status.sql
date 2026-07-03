CREATE OR REPLACE PROCEDURE update_credit_application_status(
    p_application_id BIGINT
)
LANGUAGE plpgsql
AS $$
DECLARE 
    v_customer_id BIGINT;
    v_customer_name VARCHAR;
    v_customer_birth_date DATE;
    v_age INT;
    v_dbr NUMERIC;
    v_monthly_installment NUMERIC;
    v_loan_amount NUMERIC;
    v_tenor_month INT;
    v_monthly_income NUMERIC;
    v_credit_status TEXT;
    v_decision_reason TEXT;
BEGIN
    -- 1-2: Get data
    SELECT 
        ca.customer_id, 
        c.full_name, 
        c.birth_date, 
        ca.loan_amount, 
        ca.tenor_months,
        c.monthly_income
    INTO 
        v_customer_id, 
        v_customer_name, 
        v_customer_birth_date, 
        v_loan_amount, 
        v_tenor_month,
        v_monthly_income
    FROM fifapp_credit_2.credit_applications ca
    JOIN fifapp_credit_2.customers c 
        ON ca.customer_id = c.id
    WHERE ca.id = p_application_id;

    v_age := EXTRACT(YEAR FROM AGE(v_customer_birth_date))::INT;

    v_monthly_installment := calculate_monthly_installment(
        v_loan_amount, 
        v_tenor_month
    );

    v_dbr := calculate_dbr(
        v_monthly_installment,
        v_monthly_income
    );

    v_credit_status := determine_credit_status(v_dbr, v_age, v_monthly_income);

	IF v_credit_status = 'APPROVED' THEN 
		v_decision_reason := 'Approved: Memenuhi syarat';
	ELSEIF v_credit_status = 'MANUAL_REVIEW' THEN
		v_decision_reason := 'Butuh review manual';
	ELSE 
		v_decision_reason := 'Rejected: Gagal Scoring';
	END IF;
		
    UPDATE fifapp_credit_2.credit_applications
    SET 
        status = v_credit_status,
        approved_at = CASE WHEN v_credit_status = 'APPROVED' THEN NOW() ELSE NULL END,
        rejected_at = CASE WHEN v_credit_status = 'REJECTED' THEN NOW() ELSE NULL END,
        manual_review_at = CASE WHEN v_credit_status = 'MANUAL_REVIEW' THEN NOW() ELSE NULL END,
        cancelled_at = CASE WHEN v_credit_status = 'CANCELLED' THEN NOW() ELSE NULL END,
        decision_reason = v_decision_reason,
        updated_at = NOW()
    WHERE id = p_application_id;

    RAISE NOTICE 
        'CUSTOMER_ID: % NAME: % AGE: % INSTALLMENT: % DBR: % STATUS: % REASON: %',
        v_customer_id,
        v_customer_name,
        v_age,
        v_monthly_installment,
        v_dbr,
        v_credit_status,
        v_decision_reason;

END;
$$;

call update_credit_application_status(25);

select id, status from credit_applications where id = 25;