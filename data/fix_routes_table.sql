-- Fix routes table: change source and destination from INTEGER to VARCHAR
-- Run this in pgAdmin or DBeaver on the fleettrack database

ALTER TABLE routes
    ALTER COLUMN source      TYPE VARCHAR(100) USING source::text,
    ALTER COLUMN destination TYPE VARCHAR(100) USING destination::text;

-- Verify the change
SELECT column_name, data_type
FROM information_schema.columns
WHERE table_name = 'routes';
