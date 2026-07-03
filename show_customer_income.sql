create or replace procedure show_customer_income(p_customer_id bigint)
language plpgsql
as $$
declare 
v_customer_name varchar;
v_monthly_income numeric;
begin
	select full_name, monthly_income
	into v_customer_name, v_monthly_income
	from fifapp_credit_2.customers
	where id = p_customer_id;
	raise notice 'Customer: %, Income: %', v_customer_name, v_monthly_income;
end;
$$;