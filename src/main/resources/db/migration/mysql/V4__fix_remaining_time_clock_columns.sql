-- Fix time_clock column names

ALTER TABLE time_clock
    RENAME COLUMN description TO description_time_clock,
    RENAME COLUMN location TO location_time_clock,
    RENAME COLUMN type TO type_time_clock;


-- Standardise employer date precision

ALTER TABLE employer
    MODIFY COLUMN created_at_employer DATETIME(6) NOT NULL,
    MODIFY COLUMN updated_at_employer DATETIME(6) NOT NULL;


-- Update employee profile enum

ALTER TABLE employee
    MODIFY COLUMN profile ENUM(
        'ROLE_ADMIN',
        'ROLE_USER'
    ) NOT NULL;


-- Update time clock type enum

ALTER TABLE time_clock
    MODIFY COLUMN type_time_clock ENUM(
        'BREAK_END',
        'BREAK_START',
        'CLOCK_IN',
        'CLOCK_OUT',
        'LUNCH_END',
        'LUNCH_START'
    ) NOT NULL;