create or replace function calculate_max_installment(monthly_income numeric)
returns numeric
language plpgsql
as $$
begin
	return monthly_income * 0.3;
end;
$$;