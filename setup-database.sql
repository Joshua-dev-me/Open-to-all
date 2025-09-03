-- Task Manager Database Setup
-- Run this in MySQL command line or MySQL Workbench

CREATE DATABASE IF NOT EXISTS taskmanager;
USE taskmanager;

-- Tasks table
CREATE TABLE IF NOT EXISTS tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED') DEFAULT 'PENDING',
    priority ENUM('LOW', 'MEDIUM', 'HIGH') DEFAULT 'MEDIUM',
    due_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO tasks (title, description, status, priority, due_date) VALUES
('Complete project documentation', 'Write comprehensive documentation for the Task Manager application', 'PENDING', 'HIGH', '2024-01-15'),
('Review code quality', 'Perform code review and refactoring', 'IN_PROGRESS', 'MEDIUM', '2024-01-10'),
('Setup CI/CD pipeline', 'Configure continuous integration and deployment', 'PENDING', 'LOW', '2024-01-20'),
('Database optimization', 'Optimize database queries and indexes', 'COMPLETED', 'MEDIUM', '2024-01-05');

-- Show the created data
SELECT * FROM tasks;

