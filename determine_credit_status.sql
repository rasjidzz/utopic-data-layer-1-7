CREATE OR REPLACE FUNCTION determine_credit_status(
    p_dbr_percentage NUMERIC,
    p_customer_age integer,
    p_monthly_salary numeric
)
RETURNS text
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN CASE
        -- Rule 1: Age < 21
        WHEN p_customer_age < 21 THEN 'REJECTED'

        -- Rule 2: Salary < 3,000,000
        WHEN p_monthly_salary < 3000000 THEN 'REJECTED'

        -- Rule 3: DBR ≤ 35%
        WHEN p_dbr_percentage <= 35 THEN 'APPROVED'

        -- Rule 4: DBR > 35% and ≤ 50%
        WHEN p_dbr_percentage <= 50 THEN 'MANUAL_REVIEW'

        -- Rule 5: DBR > 50%
        ELSE 'REJECTED'
    END;
END;
$$;

