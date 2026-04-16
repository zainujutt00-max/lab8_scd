package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String HOST_URL =
        System.getProperty("chatapp.db.host", "jdbc:mysql://127.0.0.1:3306/");
    private static final String DATABASE_NAME =
        System.getProperty("chatapp.db.name", "chat_app");
    private static final String USER =
        System.getProperty("chatapp.db.user", "root");
    private static final String PASSWORD =
        System.getProperty("chatapp.db.password", "");
    private static final String CONNECTION_OPTIONS =
        "?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private static volatile boolean initialized;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("MySQL JDBC driver not found.", e);
        }
    }

    public static Connection getConnection() {
        try {
            initializeDatabase();
            return DriverManager.getConnection(
                HOST_URL + DATABASE_NAME + CONNECTION_OPTIONS,
                USER,
                PASSWORD
            );
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to connect to MySQL database.", e);
        }
    }

    private static synchronized void initializeDatabase() throws SQLException {
        if (initialized) {
            return;
        }

        try (Connection con = DriverManager.getConnection(
                HOST_URL + CONNECTION_OPTIONS,
                USER,
                PASSWORD
            );
            Statement statement = con.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DATABASE_NAME);
        }

        try (Connection con = DriverManager.getConnection(
                HOST_URL + DATABASE_NAME + CONNECTION_OPTIONS,
                USER,
                PASSWORD
            );
            Statement statement = con.createStatement()) {
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS friends (
                    name VARCHAR(255) PRIMARY KEY,
                    contact VARCHAR(255),
                    email VARCHAR(255)
                )
                """);
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS inbox (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    friend_name VARCHAR(255),
                    message TEXT,
                    date DATETIME,
                    FOREIGN KEY (friend_name) REFERENCES friends(name)
                )
                """);
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS store (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(255)
                )
                """);
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS mobile (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(255),
                    price DOUBLE,
                    store_id INT,
                    FOREIGN KEY (store_id) REFERENCES store(id)
                )
                """);
        }

        initialized = true;
    }
}
