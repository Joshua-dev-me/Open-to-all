package com.taskmanager;

import javax.swing.*;

/**
 * Simple Task Manager App that can run without database
 */
public class SimpleTaskManagerApp {
    
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }

        // Show a simple message for now
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(null,
                "Task Manager App is ready!\n\n" +
                "To run the full application:\n" +
                "1. Install MySQL\n" +
                "2. Download MySQL Connector JAR\n" +
                "3. Set up database\n" +
                "4. Run the complete application\n\n" +
                "For now, this is a demo version.",
                "Task Manager App",
                JOptionPane.INFORMATION_MESSAGE);
        });
    }
}
