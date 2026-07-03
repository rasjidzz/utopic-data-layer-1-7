-- Excercise -- 

-- Soal 1 CUSTOMERS --
-- Based on City --
-- Study Case -- 
explain analyze 
SELECT *
FROM customers
WHERE city = 'Bogor';

CREATE INDEX idx_city
ON customers(city);

drop index idx_city

-- Before -- 
-- Planning -> 0,157
-- Exce -> 3,41 

-- After -- 
-- Planning -> 0,678 ms
-- Exce -> 1,07 ms

-- Based on income_range --
explain analyze 
SELECT *
FROM customers
WHERE income_range = 'HIGH';

CREATE INDEX idx_income_range
ON customers(income_range);

drop index idx_income_range

-- Before -- 
-- Planning -> 0,16
-- Exce -> 2,662 ms

-- After -- 
-- Planning -> 0,425 ms
-- Exce -> 1,34 ms

-- Soal 3 Dealers --
explain analyze
SELECT *
FROM dealers
WHERE city = 'Jakarta'
  AND region = 'West';

-- Composite city, region -- 
CREATE INDEX idx_dealers_city_region
ON dealers(city, region);

drop index idx_dealers_city_region

-- Before -- 
-- 0,142
-- 0,102

-- After -- 
-- 0,176 ms 
-- 0,075

-- Composite region, city -- 
explain analyze
SELECT region, city
FROM dealers
WHERE region = 'Jabodetabek'
  AND city = 'Jakarta';

CREATE INDEX idx_dealers_region_city
ON dealers(region,city);

drop index idx_dealers_region_city

-- Before -- 
-- 0,416
-- 0,157

-- After -- 
-- 0,166 
-- 0,217

-- Soal 4 Vehicles --
explain analyze 
SELECT *
FROM vehicles
WHERE dealer_id = 10;

create index idx_vehicles on vehicles(dealer_id)

-- Before -- 
-- 0,114
-- 0,410

-- After -- 
-- 0,658 
-- 0,247

-- Soal 5 Vehicles --
explain analyze
SELECT *
FROM vehicles
WHERE brand = 'Toyota'
  AND model = 'Avanza';

create index idx_vehicles_brand_model on vehicles(brand, model)
drop index idx_vehicles_brand_model

-- Before -- 
-- 0,389
-- 0,708

-- After -- 
-- 0,179 
-- 0,109

-- Soal 6 Vehicle --
explain analyze
SELECT *
FROM vehicles
WHERE vehicle_type = 'Car'
  AND vehicle_category = 'MPV';

create index idx_vehicles_type_category on vehicles(vehicle_type, vehicle_category)

-- Soal 7 Credit Applications --
explain analyze 
SELECT *
FROM credit_applications
WHERE customer_id = 1001;

create index idx_credit_applications_customer_id on credit_applications(customer_id)

-- Soal 8 Credit Applications --
explain analyze
SELECT *
FROM credit_applications
WHERE vehicle_id = 501;

create index idx_credit_applications_vehicle_id on credit_applications(vehicle_id)

--Planning Time: 0.122 ms
--Execution Time: 3.234 ms

--Planning Time: 0.407 ms
--Execution Time: 0.111 ms

-- Soal 9 Credit Applications --
explain analyze
SELECT *
FROM credit_applications
WHERE branch_id = 3;

create index idx_credit_applications_branch_id on credit_applications(branch_id)

--Planning Time: 0.116 ms
--Execution Time: 3.700 ms

--Planning Time: 0.407 ms
--Execution Time: 0.803 ms

-- Soal 10 Credit Applications --
explain analyze
SELECT *
FROM credit_applications
WHERE created_by = 15;

create index idx_credit_applications_created_by on credit_applications(created_by)

Planning Time: 0.182 ms
Execution Time: 3.751 ms

Planning Time: 0.448 ms
Execution Time: 0.278 ms

-- Soal 11 Credit Applications --
explain analyze
SELECT *
FROM credit_applications
WHERE application_date = DATE '2026-06-01';

create index idx_credit_applications_application_date on credit_applications(application_date)

--Planning Time: 0.177 ms
--Execution Time: 3.755 ms
--
--Planning Time: 0.462 ms
--Execution Time: 0.176 ms

-- Soal 12 Credit Applications --
explain analyze
SELECT *
FROM credit_applications
WHERE status = 'REJECTED';

create index idx_credit_applications_status on credit_applications(status)
drop index idx_credit_applications_status

--Planning Time: 0.127 ms
--Execution Time: 4.104 ms

--Planning Time: 0.433 ms
--Execution Time: 6.294 ms

-- Soal 13 Credit Applications -- 
explain analyze
SELECT *
FROM credit_applications
WHERE branch_id = 3
  AND application_date BETWEEN DATE '2026-06-01' AND DATE '2026-06-30'
  AND status = 'APPROVED';

create index idx_credit_applications_branch_id_application_date_status on credit_applications(branch_id, application_date, status)

--Planning Time: 0.417 ms
--Execution Time: 0.332 ms

--Planning Time: 0.620 ms
--Execution Time: 0.246 ms

-- Soal 14 Risk Assessments -- 
explain ANALYZE
SELECT *
FROM risk_assessments
WHERE assessed_by = 995;

create index idx_risk_assesments_assessed_by on risk_assessments(assessed_by)

--Planning Time: 0.106 ms
--Execution Time: 2.381 ms

--Planning Time: 0.570 ms
--Execution Time: 0.250 ms

-- Soal 15 Risk Assessments -- 
explain analyze SELECT *
FROM risk_assessments
WHERE decision = 'APPROVED';

create index idx_risk_assessments_decision on risk_assessments(decision)

--Planning Time: 0.124 ms
--Execution Time: 4.352 ms
--
--Planning Time: 0.416 ms
--Execution Time: 4.140 ms

-- Soal 16 Risk Assessments -- 
explain analyze
SELECT *
FROM risk_assessments
WHERE risk_level = 'HIGH';

create index idx_risk_assessments_risk_level on risk_assessments(risk_level)

--Planning Time: 0.111 ms
--Execution Time: 3.318 ms
--
--Planning Time: 0.453 ms
--Execution Time: 3.000 ms

-- Soal 17 --
explain analyze SELECT *
FROM risk_assessments
WHERE assessed_at >= TIMESTAMP '2026-06-01 00:00:00';

create index risk_assessments_assessed_at on risk_assessments(assessed_at)

--Planning Time: 0.134 ms
--Execution Time: 2.409 ms
--
--Planning Time: 0.474 ms
--Execution Time: 0.784 ms

-- Soal 18 --
explain analyze
SELECT *
FROM installments
WHERE credit_application_id = 1001;

create index installments_credit_application_id on installments(credit_application_id)

--Planning Time: 0.923 ms
--Execution Time: 1.960 ms

--Planning Time: 0.533 ms
--Execution Time: 0.092 ms

-- Soal 19 --
explain analyze
SELECT *
FROM installments
WHERE due_date = DATE '2026-06-25';

create index idx_installments_due_date on installments(due_date)

--Planning Time: 0.121 ms
--Execution Time: 17.574 ms
--
--Planning Time: 0.443 ms
--Execution Time: 1.044 ms

-- Soal 20 --
explain analyze
SELECT *
FROM installments
WHERE status = 'UNPAID';

create index idx_installments_status on installments(status)

--Planning Time: 0.117 ms
--Execution Time: 21.731 ms
--
--Planning Time: 0.514 ms
--Execution Time: 38.676 ms

-- Soal 21 -- 
explain analyze
SELECT *
FROM installments
WHERE status = 'UNPAID'
  AND due_date <= DATE '2026-06-25';

create index idx_installments_status_due_date on installments(status, due_date)
drop index idx_installments_status_due_date

--Planning Time: 0.421 ms
--Execution Time: 32.225 ms
--
--Planning Time: 0.686 ms
--Execution Time: 23.953 ms

-- Soal 22 --
explain analyze
SELECT *
FROM payments
WHERE installment_id = 88;

create index idx_payments_installments_id on payments(installment_id)

Planning Time: 0.141 ms
Execution Time: 26.651 ms

Planning Time: 0.657 ms
Execution Time: 0.139 ms

-- Soal 23 -- 
explain analyze SELECT *
FROM payments
WHERE paid_by = 12;

create index idx_payments_paid_by on payments(paid_by)

--Planning Time: 0.107 ms
--Execution Time: 18.478 ms
--
--Planning Time: 0.749 ms
--Execution Time: 1.454 ms

-- Soal 24 -- 
explain analyze SELECT *
FROM payments
WHERE payment_date = DATE '2026-06-25';

create index idx_payments_payment_date on payments(payment_date)

--Planning Time: 0.159 ms
--Execution Time: 21.439 ms

--Planning Time: 0.621 ms
--Execution Time: 2.051 ms

-- Soal 25 --
explain analyze SELECT *
FROM payments
WHERE payment_method = 'TRANSFER'
  AND payment_channel = 'MOBILE_BANKING';

create index idx_payments_payment_method_payment_channel on payments(payment_method, payment_channel)

--Planning Time: 0.229 ms
--Execution Time: 29.298 ms
--
--Planning Time: 0.635 ms
--Execution Time: 0.096 ms

-- Soal 26 -- 
explain analyze
SELECT *
FROM audit_logs
WHERE user_id = 5;

create index idx_audit_logs_user_id on audit_logs(user_id)

--Planning Time: 0.818 ms
--Execution Time: 36.666 ms
--
--Planning Time: 0.642 ms
--Execution Time: 1.495 ms

-- Soal 27 --
explain analyze
SELECT *
FROM audit_logs
WHERE entity_name = 'credit_applications'
  AND entity_id = 1001;

create index idx_audit_logs_entity_name_entity_id on audit_logs(entity_name, entity_id)

--Planning Time: 0.163 ms
--Execution Time: 29.974 ms
--
--Planning Time: 0.925 ms
--Execution Time: 0.198 ms

-- Soal 28 --
explain analyze SELECT *
FROM audit_logs
WHERE action = 'UPDATE';

create index idx_audit_logs_action on audit_logs(action)

--Planning Time: 0.154 ms
--Execution Time: 30.682 ms
--
--Planning Time: 0.493 ms
--Execution Time: 4.133 ms

-- Soal 29 --
explain analyze
SELECT *
FROM audit_logs
WHERE created_at >= TIMESTAMP '2026-06-01 00:00:00';

create index idx_audit_logs_created_at on audit_logs(created_at)

--Planning Time: 0.160 ms
--Execution Time: 40.576 ms
--
--Planning Time: 0.623 ms
--Execution Time: 25.226 ms

