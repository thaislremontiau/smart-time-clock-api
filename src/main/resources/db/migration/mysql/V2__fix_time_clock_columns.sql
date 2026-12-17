ALTER TABLE time_clock
    RENAME COLUMN created_at TO created_at_time_clock;

ALTER TABLE time_clock
    RENAME COLUMN updated_at TO updated_at_time_clock;