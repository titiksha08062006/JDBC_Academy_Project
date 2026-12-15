
package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

 class Main {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/vehical_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "titiksha-m";
    public static void main(String[] args) {

        System.out.println("Starting JDBC Application...");

        try (Connection connection = getConnection()) {

            System.out.println("Database Connected Successfully!");

            // Display database details
            System.out.println("Database Name: " + connection.getCatalog());

            System.out.println("Connection Status: " + !connection.isClosed());

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    // Main method
    
}
