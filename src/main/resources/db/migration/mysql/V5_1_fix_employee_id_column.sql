ALTER TABLE employee
    ADD CONSTRAINT uk_employee_employee_id
    UNIQUE (employee_id);