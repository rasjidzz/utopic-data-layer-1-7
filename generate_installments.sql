create or replace procedure generate_installments(
	p_application_id BIGINT
)
language plpgsql
as $$
DECLARE 
	v_application_date DATE;
	v_loan_amount NUMERIC;
	v_tenor_months INT;
	v_status TEXT;
	v_monthly_installment numeric;
	v_installment_exist bool;
	v_approved_at date;
begin
	select 
		created_at, 
		loan_amount, 
		tenor_months, 
		status, 
		approved_at
	into
		v_application_date,
		v_loan_amount,
		v_tenor_months,
		v_status,
		v_approved_at
	from fifapp_credit_2.credit_applications ca
	where ca.id = p_application_id;

   IF NOT FOUND THEN
        RAISE EXCEPTION 'Application dengan id % tidak ditemukan', p_application_id;
    END IF;

	v_monthly_installment = calculate_monthly_installment(v_loan_amount, v_tenor_months);

    IF v_status <> 'APPROVED' THEN
        RAISE EXCEPTION 'Application id % belum APPROVED (status: %)', p_application_id, v_status;
    END IF;

    IF v_approved_at IS NULL THEN
        RAISE EXCEPTION 'Application id % belum memiliki approved_at', p_application_id;
    END IF;

	
	SELECT EXISTS (
	        SELECT 1
	        FROM fifapp_credit_2.installments
	        WHERE credit_application_id = p_application_id
	    ) 
	    INTO v_installment_exist;


    IF v_installment_exist THEN
        RAISE EXCEPTION 'Installment untuk application id % sudah pernah digenerate', p_application_id;
    END IF;


    IF v_tenor_months IS NULL OR v_tenor_months <= 0 THEN
        RAISE EXCEPTION 'Tenor tidak valid untuk application id % (tenor: %)', p_application_id, v_tenor_months;
    END IF;


	FOR counter IN 1..v_tenor_months LOOP
        INSERT INTO fifapp_credit_2.installments
        (
            credit_application_id, 
            installment_number, 
            due_date, 
            amount, 
            paid_amount, 
            outstanding_amount, 
            payment_date, 
            days_overdue, 
            status, 
            created_at, 
            updated_at
        )
        VALUES(
            p_application_id, 
            counter, 
            (v_approved_at + counter * INTERVAL '1 month'),
            v_monthly_installment, 
            0.00, 
            v_monthly_installment, 
            NULL, 
            0, 
            'UNPAID', 
            NOW(), 
            NOW()
        );
    END LOOP;

    RAISE NOTICE 'Application Id : %', p_application_id;
	raise notice 'Status : %', v_status;
	raise notice 'Tenor Month : %', v_tenor_months;
	RAISE NOTICE 'Monthly Installment : %', v_monthly_installment;
	raise notice 'Installment Exist: %', v_installment_exist;

end;
$$;


	--	cek apakah approve atau tidak
--	if v_status = 'APPROVED' THEN 
--		-- Cek apakah sudah ada di installments
--		SELECT EXISTS (
--		    SELECT 1
--		    FROM installments
--		    WHERE credit_application_id = p_application_id
--		) into v_installment_exist;
--		if v_installment_exist then 
--			-- Ini Klo sudah ada
--			raise notice 'Ini Sudah ada';
--		else 
--			-- Kalau belum ada, Loop sebanyak Tenor Month
--			FOR counter IN 1..v_tenor_months LOOP
--				INSERT INTO fifapp_credit_2.installments
--					(credit_application_id, 
--					installment_number, 
--					due_date, 
--					amount, 
--					paid_amount, 
--					outstanding_amount, 
--					payment_date, 
--					days_overdue, 
--					status, 
--					created_at, 
--					updated_at)
--					VALUES(
--						p_application_id, 
--						counter, 
--						(v_approved_at + (counter || ' month')::interval),
--						v_monthly_installment, 
--						0.00, 
--						v_monthly_installment, 
--						NULL, 
--						0, 
--						'UNPAID', 
--						now(), 
--						now()
--					);
--			END LOOP;
--		end if;
--	else 
--		raise notice 'ini engga lanjut'; 
--	end if;
	
--	RAISE NOTICE 'Application Id : %', p_application_id;
--	raise notice 'Status : %', v_status;
--	raise notice 'Tenor Month : %', v_tenor_months;
--	RAISE NOTICE 'Monthly Installment : %', v_monthly_installment;
--	raise notice 'Installment Exist: %', v_installment_exist;
--end;
--$$;

SELECT EXISTS (
		    SELECT 1
		    FROM installments
		    WHERE credit_application_id = 3
		);

select * from installments;

call generate_installments(25);