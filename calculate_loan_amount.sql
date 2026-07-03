CREATE OR REPLACE FUNCTION calculate_loan_amount(
    p_vehicle_price NUMERIC,
    p_dp_amount NUMERIC
)
RETURNS NUMERIC
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN round((p_vehicle_price - p_dp_amount),2);
END;
$$;
