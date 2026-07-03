CREATE OR REPLACE FUNCTION calculate_monthly_installment(
    p_loan_amount NUMERIC,
    p_tenor_month NUMERIC
)
RETURNS NUMERIC
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN round((p_loan_amount / p_tenor_month),2);
END;
$$;

select calculate_monthly_installment(22639926.70, 18)