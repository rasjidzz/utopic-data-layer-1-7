create or replace function fifapp_credit_2.count_credit_application_by_status(
	p_application_id bigint
)
returns bigint
language plpgsql
as $$
declare 
	v_sql text;
	v_total_applications bigint;
begin
	if p_status is null then
		raise exception 'Status cannot be null'
			using errcode = '22004';
	end if;
	
	v_sql := FORMAT(
		'select count(*)
		from %I.%I
		WHERE STATUS = $1',
		'fifapp_credit_2',
		'credit_applications'
	);
	
	execute v_sql
	into v_total_applications
	using p_status;
	
	return v_total_applications;
end;
$$;
