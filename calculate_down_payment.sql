create or replace function calculate_down_payment(price numeric, dp numeric)
returns numeric
language plpgsql
as $$
begin
	return price * dp / 100;
end;
$$;
