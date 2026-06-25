-- ====================================================================
-- FleetTrack Database Schema for PostgreSQL
-- Database: fleettrack
-- ====================================================================

-- Drop existing tables (optional – uncomment if you want a fresh start)
-- DROP TABLE IF EXISTS vehicles CASCADE;
-- DROP TABLE IF EXISTS drivers CASCADE;
-- DROP TABLE IF EXISTS trips CASCADE;
-- DROP TABLE IF EXISTS fuel CASCADE;
-- DROP TABLE IF EXISTS cargo CASCADE;
-- DROP TABLE IF EXISTS routes CASCADE;

-- Vehicles
CREATE TABLE IF NOT EXISTS vehicles (
    id   INTEGER PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

-- Drivers
CREATE TABLE IF NOT EXISTS drivers (
    id    INTEGER PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    score INTEGER NOT NULL DEFAULT 0
);

-- Trips
CREATE TABLE IF NOT EXISTS trips (
    trip_id     INTEGER PRIMARY KEY,
    source      VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    status      VARCHAR(50)  NOT NULL
);

-- Fuel Analytics
CREATE TABLE IF NOT EXISTS fuel (
    day         INTEGER NOT NULL,
    fuel_litres INTEGER NOT NULL
);

-- Cargo Optimization
CREATE TABLE IF NOT EXISTS cargo (
    item_no   INTEGER NOT NULL,
    weight    INTEGER NOT NULL,
    value     INTEGER NOT NULL,
    capacity  INTEGER NOT NULL,
    max_value INTEGER NOT NULL
);

-- Routes
CREATE TABLE IF NOT EXISTS routes (
    source      VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    distance    INTEGER NOT NULL
);

-- ====================================================================
-- Optional: Indexes for performance
-- ====================================================================

-- CREATE INDEX idx_drivers_score ON drivers(score DESC);
-- CREATE INDEX idx_fuel_day ON fuel(day);
-- CREATE INDEX idx_routes_src ON routes(source);
