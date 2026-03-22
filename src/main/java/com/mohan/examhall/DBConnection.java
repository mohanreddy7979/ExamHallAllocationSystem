package com.mohan.examhall;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String URL = "jdbc:h2:./examhallDB";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    static {
        try {
            // Forcefully load H2 driver
            Class.forName("org.h2.Driver");
            initDB();
        } catch (ClassNotFoundException e) {
            System.err.println("❌ H2 Driver not found. Make sure h2-*.jar is in the classpath.");
            e.printStackTrace();
        }
    }

    private static void initDB() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS students (id INT PRIMARY KEY, name VARCHAR(255), group_name VARCHAR(255))");
            stmt.execute("CREATE TABLE IF NOT EXISTS halls (id INT PRIMARY KEY, name VARCHAR(255), capacity INT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS allocations (student_id INT PRIMARY KEY, hall_id INT)");
        } catch (SQLException e) {
            System.err.println("❌ Database initialization failed.");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}