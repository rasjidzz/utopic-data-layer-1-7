/*  Simple Trigger App 01
  Purpose :
 	- automatically calculate loan_amount when a credit app is inserted
  	- recalculate loan amount when vehicle price or dp amount is updated
 	- reuse the existing helper function calculate_loan_amount (numeric, numeric)
 	- business flow :
	* 	- vehicle price + dp amount
	* 	- trigger calculates loan amount
	* 	- credit app row is saved with consistent loan amount
	*
 	- run after:
	* 	- OLTP schema has been created
	* 	- function calculate loan amount exists
*/

create or replace function fifapp_credit_2.automate_calculate_loan_amount_when_credit_app_inserted()
returns trigger as $$
begin
	new.loan_amount := fifapp_credit_2.calculate_loan_amount(new.vehicle_price, new.dp_amount);
	return new;
end;
$$ language plpgsql;


create trigger trigger_calculate_loan_amount
before insert or update of vehicle_price, dp_amount on credit_applications
for each row
execute function automate_calculate_loan_amount_when_credit_app_inserted();