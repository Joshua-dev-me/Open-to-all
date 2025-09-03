package com.taskmanager;

import com.taskmanager.ui.TaskManagerGUI;
import com.taskmanager.util.DatabaseConnection;

import javax.swing.*;

/**
 * Main application class for Task Manager
 */
public class TaskManagerApp {
    
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }

        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            JOptionPane.showMessageDialog(null,
                "Failed to connect to database. Please check your database configuration.\n" +
                "Database URL: " + DatabaseConnection.getUrl() + "\n" +
                "Username: " + DatabaseConnection.getUsername(),
                "Database Connection Error",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Start the GUI application
        SwingUtilities.invokeLater(() -> {
            try {
                TaskManagerGUI gui = new TaskManagerGUI();
                gui.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Error starting application: " + e.getMessage(),
                    "Application Error",
                    JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                System.exit(1);
            }
        });
    }
}
