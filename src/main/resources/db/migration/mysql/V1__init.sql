-- Employer table
CREATE TABLE employer (
    id BIGINT NOT NULL AUTO_INCREMENT,
    abn_employer VARCHAR(255) NOT NULL,
    updated_at_employer DATETIME NOT NULL,
    created_at_employer DATETIME NOT NULL,
    name_employer VARCHAR(255) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Employee table
CREATE TABLE employee (
    id BIGINT NOT NULL AUTO_INCREMENT,
    employee_id VARCHAR(255) NOT NULL,
    updated_at_employee DATETIME(6) NOT NULL,
    created_at_employee DATETIME(6) NOT NULL,
    email_employee VARCHAR(255) NOT NULL,
    name_employee VARCHAR(255) NOT NULL,
    profile VARCHAR(255) NOT NULL,
    hours_lunch_employee FLOAT DEFAULT NULL,
    hours_worked_employee FLOAT DEFAULT NULL,
    password_employee VARCHAR(255) NOT NULL,
    hourly_rate_employee DECIMAL(19,2) DEFAULT NULL,
    employer_id BIGINT DEFAULT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_employee_employer
        FOREIGN KEY (employer_id) REFERENCES employer(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Time Clock table
CREATE TABLE time_clock (
    id BIGINT NOT NULL AUTO_INCREMENT,
    date DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    created_at DATETIME(6) NOT NULL,
    description VARCHAR(255) DEFAULT NULL,
    location VARCHAR(255) DEFAULT NULL,
    type VARCHAR(255) NOT NULL,
    employee_id BIGINT DEFAULT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_time_clock_employee
        FOREIGN KEY (employee_id) REFERENCES employee(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
