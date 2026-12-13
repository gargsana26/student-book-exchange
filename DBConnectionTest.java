package utility;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionTest {
    public static void main(String[] args) {
        try (Connection connection = DBConnection.getConnection()) {
            System.out.println("JDBC connection successful!");
            System.out.println("Database: " + connection.getCatalog());
            System.out.println("Connected: " + !connection.isClosed());
        } catch (SQLException e) {
            System.out.println("JDBC connection failed: " + e.getMessage());
            System.out.println("Check that MySQL Server is running, the database exists, the Connector/J JAR is in lib/, and config/db.properties has the correct password.");
        }
    }
}
