package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton PostgreSQL connection manager.
 * DB     : fleettrack
 * User   : postgres
 * Pass   : root
 */
public class DBConnection {

    private static final String URL      = "jdbc:postgresql://localhost:5432/fleettrack";
    private static final String USER     = "postgres";
    private static final String PASSWORD = "root";

    private static Connection connection = null;

    // Private constructor – no instantiation
    private DBConnection() {}

    /**
     * Returns the shared Connection. Creates it on first call.
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("[DB] Connected to PostgreSQL – fleettrack");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("[DB] ERROR: PostgreSQL JDBC driver not found.");
            System.out.println("     → Add postgresql-<version>.jar to your build path.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("[DB] ERROR: Could not connect to fleettrack database.");
            e.printStackTrace();
        }
        return connection;
    }

    /**
     * Closes the shared connection (call on application exit).
     */
    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
