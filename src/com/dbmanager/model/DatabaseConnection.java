package com.dbmanager.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    private static DatabaseConnection instance;
    private Connection connection;
    private DatabaseConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
        }
    }
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    public boolean connect(String url, String user, String password) {
        try {
            int lastSlash = url.lastIndexOf("/");
            String baseUrl = url.substring(0, lastSlash);
            String dbName = url.substring(lastSlash + 1);
            if (dbName.contains("?")) dbName = dbName.substring(0, dbName.indexOf("?"));
            
            Connection tempConn = DriverManager.getConnection(baseUrl, user, password);
            
            System.out.println("Available databases (catalogs):");
            try (ResultSet rs = tempConn.getMetaData().getCatalogs()) {
                boolean found = false;
                while (rs.next()) {
                    String catalog = rs.getString(1);
                    System.out.println("- " + catalog);
                    if (catalog.equalsIgnoreCase(dbName)) {
                        found = true;
                    }
                }
                if (!found) {
                    tempConn.close();
                    return false;
                }
            }
            tempConn.close();
            
            connection = DriverManager.getConnection(url, user, password);
            return true;
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            return false;
        }
    }
    public void disconnect() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error during disconnection: " + e.getMessage());
            }
        }
    }
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            throw new SQLException("No active database connection");
        }
        return connection;
    }
    public ResultSet executeQuery(String query) throws SQLException {
        if (connection == null || connection.isClosed()) {
            throw new SQLException("No active database connection");
        }
        Statement stmt = connection.createStatement();
        return stmt.executeQuery(query);
    }
    
    public int executeUpdate(String query) throws SQLException {
        if (connection == null || connection.isClosed()) {
            throw new SQLException("No active database connection");
        }
        Statement stmt = connection.createStatement();
        return stmt.executeUpdate(query);
    }
    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}