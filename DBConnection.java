package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Central JDBC connection factory for the Student Book Exchange System. */
public final class DBConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://127.0.0.1:3306/StudentBookExchange?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private DBConnection() { }

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream("config/db.properties")) {
            properties.load(input);
        } catch (IOException e) {
            throw new SQLException("Cannot read config/db.properties. Copy config/db.properties.example to config/db.properties and enter your MySQL password.", e);
        }

        String url = System.getenv().getOrDefault("DB_URL",
                properties.getProperty("db.url", DEFAULT_URL).trim());
        String user = System.getenv().getOrDefault("DB_USER",
                properties.getProperty("db.user", "root").trim());
        String password = System.getenv().getOrDefault("DB_PASSWORD",
                properties.getProperty("db.password", "").trim());

        if (password.isEmpty() || "CHANGE_ME".equals(password)) {
            throw new SQLException("Set your MySQL password in config/db.properties (db.password) before running the application.");
        }
        return DriverManager.getConnection(url, user, password);
    }
}
