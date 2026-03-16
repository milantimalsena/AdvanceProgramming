package utils; // This class belongs to the 'utils' package (used for utility/helper classes)

import java.sql.Connection; // Represents a connection to the database
import java.sql.DriverManager; // Used to establish a connection to database
import java.sql.SQLException; // Exception that handles database errors

/**
 * DBConnection class is responsible for creating and providing
 * a connection to the MySQL database.
 * This is a Utility class because:
 * - It contains only static members
 * - We do not create object of this class
 */
public class DBConnection {

    // Database URL Format: jdbc:mysql://hostname:port/databasename
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";

    // Database username
    private static final String DB_USER = "root";

    // Database password
    private static final String DB_PASSWORD = "1234";

    /**
     * This method creates and returns a database connection.
     * static → We can call it without creating object.
     * throws SQLException → If connection fails, it throws error.
     */
    public static Connection getConnection() throws SQLException {

        // DriverManager establishes connection using URL, username, and password
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}