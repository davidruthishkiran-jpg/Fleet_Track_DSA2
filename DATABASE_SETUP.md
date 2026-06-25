# FleetTrack PostgreSQL Integration

Your Java project is now connected to PostgreSQL!

## Connection Details

- **Database**: `fleettrack`
- **Username**: `postgres`
- **Password**: `root`
- **Host**: `localhost:5432`

## What Was Added

### 1. Database Utilities

- **`DBConnection.java`** – Singleton connection manager
- **`DBUtil.java`** – CRUD operations for all tables (mirrors CSVUtil)

### 2. Schema Creation

Tables are created automatically when you run the application. Schema includes:

- `vehicles` (id, name)
- `drivers` (id, name, score)
- `trips` (trip_id, source, destination, status)
- `fuel` (day, fuel_litres)
- `cargo` (item_no, weight, value, capacity, max_value)
- `routes` (source, destination, distance)

See `data/schema.sql` for the complete SQL schema.

### 3. Module Updates

All modules now save data to **both** CSV files and PostgreSQL:

- `VehicleManager` → saves vehicles to DB
- `DriverRanking` → saves drivers to DB
- `FuelAnalytics` → saves fuel records to DB
- `AssignedTrips` → saves trips to DB
- `CargoManager` → saves cargo optimization results to DB
- `Navigation` & `RoutePlanner` → save routes to DB

## Setup Instructions

### Step 1: Download PostgreSQL JDBC Driver

Download the latest JDBC driver from:
https://jdbc.postgresql.org/download/

**For Java 8+**, download: `postgresql-<version>.jar`

### Step 2: Add JDBC Driver to Build Path

#### If using Eclipse:
1. Right-click your project → **Build Path** → **Configure Build Path**
2. Click **Libraries** tab → **Add External JARs**
3. Select the downloaded `postgresql-<version>.jar`
4. Click **Apply and Close**

#### If using IntelliJ IDEA:
1. **File** → **Project Structure** → **Libraries**
2. Click **+** → **Java** → Select the `postgresql-<version>.jar`
3. Click **OK**

#### If using command line (javac):
```bash
javac -cp ".;path/to/postgresql-<version>.jar" src/**/*.java
java -cp ".;path/to/postgresql-<version>.jar;bin" main.FleetTrackMain
```

### Step 3: Verify Database Connection

1. Start PostgreSQL (ensure it's running)
2. Run your application
3. You should see:
   ```
   [DB] Connected to PostgreSQL – fleettrack
   [DB] Schema ready.
   ```

### Step 4: Test the Integration

Add a vehicle, driver, or trip and check PostgreSQL:

```sql
-- In your PostgreSQL client (e.g., pgAdmin, DBeaver)
SELECT * FROM vehicles;
SELECT * FROM drivers ORDER BY score DESC;
SELECT * FROM trips;
```

## Troubleshooting

### Error: "PostgreSQL JDBC driver not found"
- Make sure you've added the JDBC jar to your build path

### Error: "Could not connect to fleettrack database"
- Ensure PostgreSQL is running
- Verify database name is `fleettrack`
- Check username (`postgres`) and password (`root`) match your setup

### Change Database Credentials

Edit `src/util/DBConnection.java`:
```java
private static final String URL      = "jdbc:postgresql://localhost:5432/fleettrack";
private static final String USER     = "postgres";
private static final String PASSWORD = "root";
```

## How It Works

1. **On startup**: `FleetTrackMain` calls `DBUtil.initSchema()` to create tables
2. **On data entry**: Each module saves to both CSV (backup) and PostgreSQL (primary)
3. **On exit**: `DBConnection.close()` closes the database connection cleanly

## Next Steps

- View data in PostgreSQL using pgAdmin, DBeaver, or any SQL client
- Add queries to read from PostgreSQL instead of CSV
- Add data validation and error handling
- Create indexes for better performance (see `data/schema.sql`)

## Migration Note

Your existing CSV files in `data/` folder are preserved and still being used. The system now writes to **both** CSV and PostgreSQL, so you have a backup and can transition gradually.
