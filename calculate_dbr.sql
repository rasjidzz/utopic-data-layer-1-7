CREATE OR REPLACE FUNCTION calculate_dbr(
    p_monthly_installment NUMERIC,
    p_monthly_income NUMERIC
)
RETURNS NUMERIC
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN round((p_monthly_installment/p_monthly_income * 100),2);
END;
$$;

select calculate_dbr(500000, 4333190.17)