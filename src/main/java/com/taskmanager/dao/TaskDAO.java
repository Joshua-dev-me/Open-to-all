package com.taskmanager.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;
import com.taskmanager.util.DatabaseConnection;

/**
 * Data Access Object for Task entity
 * Handles all database operations related to tasks
 */
public class TaskDAO {

    private static final String INSERT_TASK = 
        "INSERT INTO tasks (title, description, status, priority, due_date, created_at, updated_at) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?)";
    
    private static final String SELECT_ALL_TASKS = 
        "SELECT id, title, description, status, priority, due_date, created_at, updated_at FROM tasks";
    
    private static final String SELECT_TASK_BY_ID = 
        "SELECT id, title, description, status, priority, due_date, created_at, updated_at FROM tasks WHERE id = ?";
    
    private static final String UPDATE_TASK = 
        "UPDATE tasks SET title = ?, description = ?, status = ?, priority = ?, due_date = ?, updated_at = ? WHERE id = ?";
    
    private static final String DELETE_TASK = 
        "DELETE FROM tasks WHERE id = ?";
    
    private static final String SELECT_TASKS_BY_STATUS = 
        "SELECT id, title, description, status, priority, due_date, created_at, updated_at FROM tasks WHERE status = ?";
    
    private static final String SELECT_TASKS_BY_PRIORITY = 
        "SELECT id, title, description, status, priority, due_date, created_at, updated_at FROM tasks WHERE priority = ?";
    
    private static final String SELECT_OVERDUE_TASKS = 
        "SELECT id, title, description, status, priority, due_date, created_at, updated_at FROM tasks " +
        "WHERE due_date < ? AND status != 'COMPLETED'";

    /**
     * Create a new task
     * @param task the task to create
     * @return the created task with generated ID
     * @throws SQLException if database operation fails
     */
    public Task create(Task task) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_TASK, Statement.RETURN_GENERATED_KEYS)) {
            
            statement.setString(1, task.getTitle());
            statement.setString(2, task.getDescription());
            statement.setString(3, task.getStatus().name());
            statement.setString(4, task.getPriority().name());
            statement.setDate(5, task.getDueDate() != null ? Date.valueOf(task.getDueDate()) : null);
            statement.setTimestamp(6, Timestamp.valueOf(task.getCreatedAt()));
            statement.setTimestamp(7, Timestamp.valueOf(task.getUpdatedAt()));
            
            int affectedRows = statement.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating task failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    task.setId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating task failed, no ID obtained.");
                }
            }
            
            return task;
        }
    }

    /**
     * Find a task by ID
     * @param id the task ID
     * @return Optional containing the task if found
     * @throws SQLException if database operation fails
     */
    public Optional<Task> findById(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_TASK_BY_ID)) {
            
            statement.setInt(1, id);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapResultSetToTask(resultSet));
                }
            }
            
            return Optional.empty();
        }
    }

    /**
     * Get all tasks
     * @return list of all tasks
     * @throws SQLException if database operation fails
     */
    public List<Task> findAll() throws SQLException {
        List<Task> tasks = new ArrayList<>();
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_TASKS);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                tasks.add(mapResultSetToTask(resultSet));
            }
        }
        
        return tasks;
    }

    /**
     * Update an existing task
     * @param task the task to update
     * @return true if update was successful
     * @throws SQLException if database operation fails
     */
    public boolean update(Task task) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_TASK)) {
            
            statement.setString(1, task.getTitle());
            statement.setString(2, task.getDescription());
            statement.setString(3, task.getStatus().name());
            statement.setString(4, task.getPriority().name());
            statement.setDate(5, task.getDueDate() != null ? Date.valueOf(task.getDueDate()) : null);
            statement.setTimestamp(6, Timestamp.valueOf(task.getUpdatedAt()));
            statement.setInt(7, task.getId());
            
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Delete a task by ID
     * @param id the task ID to delete
     * @return true if deletion was successful
     * @throws SQLException if database operation fails
     */
    public boolean delete(int id) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_TASK)) {
            
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Find tasks by status
     * @param status the task status
     * @return list of tasks with the specified status
     * @throws SQLException if database operation fails
     */
    public List<Task> findByStatus(TaskStatus status) throws SQLException {
        List<Task> tasks = new ArrayList<>();
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_TASKS_BY_STATUS)) {
            
            statement.setString(1, status.name());
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    tasks.add(mapResultSetToTask(resultSet));
                }
            }
        }
        
        return tasks;
    }

    /**
     * Find tasks by priority
     * @param priority the task priority
     * @return list of tasks with the specified priority
     * @throws SQLException if database operation fails
     */
    public List<Task> findByPriority(TaskPriority priority) throws SQLException {
        List<Task> tasks = new ArrayList<>();
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_TASKS_BY_PRIORITY)) {
            
            statement.setString(1, priority.name());
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    tasks.add(mapResultSetToTask(resultSet));
                }
            }
        }
        
        return tasks;
    }

    /**
     * Find overdue tasks
     * @return list of overdue tasks
     * @throws SQLException if database operation fails
     */
    public List<Task> findOverdueTasks() throws SQLException {
        List<Task> tasks = new ArrayList<>();
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_OVERDUE_TASKS)) {
            
            statement.setDate(1, Date.valueOf(LocalDate.now()));
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    tasks.add(mapResultSetToTask(resultSet));
                }
            }
        }
        
        return tasks;
    }

    /**
     * Map ResultSet to Task object
     * @param resultSet the ResultSet to map
     * @return Task object
     * @throws SQLException if mapping fails
     */
    private Task mapResultSetToTask(ResultSet resultSet) throws SQLException {
        Task task = new Task();
        task.setId(resultSet.getInt("id"));
        task.setTitle(resultSet.getString("title"));
        task.setDescription(resultSet.getString("description"));
        task.setStatus(TaskStatus.valueOf(resultSet.getString("status")));
        task.setPriority(TaskPriority.valueOf(resultSet.getString("priority")));
        
        Date dueDate = resultSet.getDate("due_date");
        if (dueDate != null) {
            task.setDueDate(dueDate.toLocalDate());
        }
        
        Timestamp createdAt = resultSet.getTimestamp("created_at");
        if (createdAt != null) {
            task.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = resultSet.getTimestamp("updated_at");
        if (updatedAt != null) {
            task.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return task;
    }
}
