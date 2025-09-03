package com.taskmanager.util;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Mock database connection for testing without MySQL
 */
public class MockDatabaseConnection {
    
    public static Connection getConnection() throws SQLException {
        throw new SQLException("Mock connection - MySQL not available");
    }
    
    public static void closeConnection(Connection connection) {
        // Mock implementation
    }
    
    public static boolean testConnection() {
        return false; // Always return false to indicate no real database
    }
    
    public static String getUrl() {
        return "jdbc:mysql://localhost:3306/taskmanager";
    }
    
    public static String getUsername() {
        return "root";
    }
}

