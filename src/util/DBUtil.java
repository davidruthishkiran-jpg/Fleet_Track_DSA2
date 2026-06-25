package util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Database utility – mirrors CSVUtil but persists data in PostgreSQL.
 *
 * Tables created automatically on first use via initSchema().
 */
public class DBUtil {

    // ── call once at startup to ensure all tables exist ───────────────────
    public static void initSchema() {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String[] ddl = {
            // vehicles
            "CREATE TABLE IF NOT EXISTS vehicles ("
            + "  id   INTEGER PRIMARY KEY,"
            + "  name VARCHAR(100) NOT NULL"
            + ")",

            // drivers
            "CREATE TABLE IF NOT EXISTS drivers ("
            + "  id    INTEGER PRIMARY KEY,"
            + "  name  VARCHAR(100) NOT NULL,"
            + "  score INTEGER NOT NULL DEFAULT 0"
            + ")",

            // trips
            "CREATE TABLE IF NOT EXISTS trips ("
            + "  trip_id     INTEGER PRIMARY KEY,"
            + "  source      VARCHAR(100) NOT NULL,"
            + "  destination VARCHAR(100) NOT NULL,"
            + "  status      VARCHAR(50)  NOT NULL"
            + ")",

            // fuel
            "CREATE TABLE IF NOT EXISTS fuel ("
            + "  day         INTEGER NOT NULL,"
            + "  fuel_litres INTEGER NOT NULL"
            + ")",

            // cargo
            "CREATE TABLE IF NOT EXISTS cargo ("
            + "  item_no   INTEGER NOT NULL,"
            + "  weight    INTEGER NOT NULL,"
            + "  value     INTEGER NOT NULL,"
            + "  capacity  INTEGER NOT NULL,"
            + "  max_value INTEGER NOT NULL"
            + ")",

            // routes
            "CREATE TABLE IF NOT EXISTS routes ("
            + "  source      VARCHAR(100) NOT NULL,"
            + "  destination VARCHAR(100) NOT NULL,"
            + "  distance    INTEGER NOT NULL"
            + ")"
        };

        try (Statement st = conn.createStatement()) {
            for (String sql : ddl) {
                st.execute(sql);
            }

            // Fix routes columns if they are still INTEGER (old schema)
            st.execute(
                "DO $$ BEGIN " +
                "  IF (SELECT data_type FROM information_schema.columns " +
                "      WHERE table_name='routes' AND column_name='source') = 'integer' THEN " +
                "    ALTER TABLE routes " +
                "      ALTER COLUMN source      TYPE VARCHAR(100) USING source::text, " +
                "      ALTER COLUMN destination TYPE VARCHAR(100) USING destination::text; " +
                "    RAISE NOTICE 'routes table columns migrated to VARCHAR'; " +
                "  END IF; " +
                "END $$"
            );

            System.out.println("[DB] Schema ready.");
        } catch (SQLException e) {
            System.out.println("[DB] ERROR creating schema: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────
    // VEHICLES
    // ──────────────────────────────────────────────────────────────────────

    /** Insert or replace a vehicle row. */
    public static void saveVehicle(int id, String name) {
        String sql = "INSERT INTO vehicles(id, name) VALUES(?,?) "
                   + "ON CONFLICT(id) DO UPDATE SET name = EXCLUDED.name";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB] saveVehicle error: " + e.getMessage());
        }
    }

    /** Returns all vehicles as [id, name] string arrays. */
    public static List<String[]> getAllVehicles() {
        return query("SELECT id, name FROM vehicles ORDER BY id",
                     new String[]{"id", "name"});
    }

    // ──────────────────────────────────────────────────────────────────────
    // DRIVERS
    // ──────────────────────────────────────────────────────────────────────

    public static void saveDriver(int id, String name, int score) {
        String sql = "INSERT INTO drivers(id, name, score) VALUES(?,?,?) "
                   + "ON CONFLICT(id) DO UPDATE SET name = EXCLUDED.name, score = EXCLUDED.score";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, score);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB] saveDriver error: " + e.getMessage());
        }
    }

    /** Returns all drivers as [id, name, score] string arrays. */
    public static List<String[]> getAllDrivers() {
        return query("SELECT id, name, score FROM drivers ORDER BY score DESC",
                     new String[]{"id", "name", "score"});
    }

    // ──────────────────────────────────────────────────────────────────────
    // TRIPS
    // ──────────────────────────────────────────────────────────────────────

    public static void saveTrip(int tripId, String source, String destination, String status) {
        String sql = "INSERT INTO trips(trip_id, source, destination, status) VALUES(?,?,?,?) "
                   + "ON CONFLICT(trip_id) DO UPDATE SET source = EXCLUDED.source, "
                   + "destination = EXCLUDED.destination, status = EXCLUDED.status";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, tripId);
            ps.setString(2, source);
            ps.setString(3, destination);
            ps.setString(4, status);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB] saveTrip error: " + e.getMessage());
        }
    }

    /** Returns all trips as [trip_id, source, destination, status] string arrays. */
    public static List<String[]> getAllTrips() {
        return query("SELECT trip_id, source, destination, status FROM trips ORDER BY trip_id",
                     new String[]{"trip_id", "source", "destination", "status"});
    }

    // ──────────────────────────────────────────────────────────────────────
    // FUEL
    // ──────────────────────────────────────────────────────────────────────

    public static void saveFuel(int day, int fuelLitres) {
        String sql = "INSERT INTO fuel(day, fuel_litres) VALUES(?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, day);
            ps.setInt(2, fuelLitres);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB] saveFuel error: " + e.getMessage());
        }
    }

    /** Returns all fuel records as [day, fuel_litres] string arrays. */
    public static List<String[]> getAllFuel() {
        return query("SELECT day, fuel_litres FROM fuel ORDER BY day",
                     new String[]{"day", "fuel_litres"});
    }

    // ──────────────────────────────────────────────────────────────────────
    // CARGO
    // ──────────────────────────────────────────────────────────────────────

    public static void saveCargo(int itemNo, int weight, int value, int capacity, int maxValue) {
        String sql = "INSERT INTO cargo(item_no, weight, value, capacity, max_value) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, itemNo);
            ps.setInt(2, weight);
            ps.setInt(3, value);
            ps.setInt(4, capacity);
            ps.setInt(5, maxValue);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB] saveCargo error: " + e.getMessage());
        }
    }

    /** Returns all cargo records as [item_no, weight, value, capacity, max_value] string arrays. */
    public static List<String[]> getAllCargo() {
        return query("SELECT item_no, weight, value, capacity, max_value FROM cargo ORDER BY item_no",
                     new String[]{"item_no", "weight", "value", "capacity", "max_value"});
    }

    // ──────────────────────────────────────────────────────────────────────
    // ROUTES
    // ──────────────────────────────────────────────────────────────────────

    public static void saveRoute(int srcIndex, int destIndex, int distance) {
        // Store place names (resolved from index) instead of raw node numbers
        String srcName  = dsa.Dijkstra.PLACES[srcIndex];
        String destName = dsa.Dijkstra.PLACES[destIndex];

        String sql = "INSERT INTO routes(source, destination, distance) VALUES(?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, srcName);
            ps.setString(2, destName);
            ps.setInt(3, distance);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("[DB] saveRoute error: " + e.getMessage());
        }
    }

    /** Returns all routes as [source, destination, distance] string arrays. */
    public static List<String[]> getAllRoutes() {
        return query("SELECT source, destination, distance FROM routes ORDER BY source",
                     new String[]{"source", "destination", "distance"});
    }

    // ──────────────────────────────────────────────────────────────────────
    // Generic query helper
    // ──────────────────────────────────────────────────────────────────────

    private static List<String[]> query(String sql, String[] columns) {
        List<String[]> result = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        if (conn == null) return result;

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String[] row = new String[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getString(columns[i]);
                }
                result.add(row);
            }
        } catch (SQLException e) {
            System.out.println("[DB] query error: " + e.getMessage());
        }
        return result;
    }
}
