package com.taskmanager.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.taskmanager.dao.TaskDAO;
import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;

/**
 * Service layer for Task business logic
 * Handles validation and business rules
 */
public class TaskService {
    private final TaskDAO taskDAO;

    public TaskService() {
        this.taskDAO = new TaskDAO();
    }

    public TaskService(TaskDAO taskDAO) {
        this.taskDAO = taskDAO;
    }

    /**
     * Create a new task with validation
     * @param task the task to create
     * @return the created task
     * @throws TaskValidationException if validation fails
     * @throws TaskServiceException if service operation fails
     */
    public Task createTask(Task task) throws TaskValidationException, TaskServiceException {
        validateTask(task);
        
        try {
            return taskDAO.create(task);
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to create task: " + e.getMessage(), e);
        }
    }

    /**
     * Get a task by ID
     * @param id the task ID
     * @return Optional containing the task if found
     * @throws TaskServiceException if service operation fails
     */
    public Optional<Task> getTaskById(int id) throws TaskServiceException {
        try {
            return taskDAO.findById(id);
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to get task by ID: " + e.getMessage(), e);
        }
    }

    /**
     * Get all tasks
     * @return list of all tasks
     * @throws TaskServiceException if service operation fails
     */
    public List<Task> getAllTasks() throws TaskServiceException {
        try {
            return taskDAO.findAll();
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to get all tasks: " + e.getMessage(), e);
        }
    }

    /**
     * Update an existing task with validation
     * @param task the task to update
     * @return true if update was successful
     * @throws TaskValidationException if validation fails
     * @throws TaskServiceException if service operation fails
     */
    public boolean updateTask(Task task) throws TaskValidationException, TaskServiceException {
        validateTask(task);
        
        if (task.getId() <= 0) {
            throw new TaskValidationException("Task ID must be greater than 0");
        }
        
        try {
            return taskDAO.update(task);
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to update task: " + e.getMessage(), e);
        }
    }

    /**
     * Delete a task by ID
     * @param id the task ID to delete
     * @return true if deletion was successful
     * @throws TaskServiceException if service operation fails
     */
    public boolean deleteTask(int id) throws TaskServiceException, TaskValidationException {
        if (id <= 0) {
            throw new TaskValidationException("Task ID must be greater than 0");
        }
        
        try {
            return taskDAO.delete(id);
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to delete task: " + e.getMessage(), e);
        }
    }

    /**
     * Get tasks by status
     * @param status the task status
     * @return list of tasks with the specified status
     * @throws TaskServiceException if service operation fails
     */
    public List<Task> getTasksByStatus(TaskStatus status) throws TaskServiceException, TaskValidationException {
        if (status == null) {
            throw new TaskValidationException("Status cannot be null");
        }
        
        try {
            return taskDAO.findByStatus(status);
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to get tasks by status: " + e.getMessage(), e);
        }
    }

    /**
     * Get tasks by priority
     * @param priority the task priority
     * @return list of tasks with the specified priority
     * @throws TaskServiceException if service operation fails
     */
    public List<Task> getTasksByPriority(TaskPriority priority) throws TaskServiceException, TaskValidationException {
        if (priority == null) {
            throw new TaskValidationException("Priority cannot be null");
        }
        
        try {
            return taskDAO.findByPriority(priority);
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to get tasks by priority: " + e.getMessage(), e);
        }
    }

    /**
     * Get overdue tasks
     * @return list of overdue tasks
     * @throws TaskServiceException if service operation fails
     */
    public List<Task> getOverdueTasks() throws TaskServiceException {
        try {
            return taskDAO.findOverdueTasks();
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to get overdue tasks: " + e.getMessage(), e);
        }
    }

    /**
     * Mark a task as completed
     * @param id the task ID
     * @return true if update was successful
     * @throws TaskServiceException if service operation fails
     */
    public boolean markTaskAsCompleted(int id) throws TaskServiceException {
        try {
            Optional<Task> taskOpt = taskDAO.findById(id);
            if (taskOpt.isPresent()) {
                Task task = taskOpt.get();
                task.setStatus(TaskStatus.COMPLETED);
                return taskDAO.update(task);
            }
            return false;
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to mark task as completed: " + e.getMessage(), e);
        }
    }

    /**
     * Get task statistics
     * @return TaskStatistics object containing counts
     * @throws TaskServiceException if service operation fails
     */
    public TaskStatistics getTaskStatistics() throws TaskServiceException {
        try {
            List<Task> allTasks = taskDAO.findAll();
            List<Task> overdueTasks = taskDAO.findOverdueTasks();
            
            long totalTasks = allTasks.size();
            long completedTasks = allTasks.stream()
                    .mapToLong(task -> task.getStatus() == TaskStatus.COMPLETED ? 1 : 0)
                    .sum();
            long pendingTasks = allTasks.stream()
                    .mapToLong(task -> task.getStatus() == TaskStatus.PENDING ? 1 : 0)
                    .sum();
            long inProgressTasks = allTasks.stream()
                    .mapToLong(task -> task.getStatus() == TaskStatus.IN_PROGRESS ? 1 : 0)
                    .sum();
            long overdueCount = overdueTasks.size();
            
            return new TaskStatistics(totalTasks, completedTasks, pendingTasks, inProgressTasks, overdueCount);
        } catch (SQLException e) {
            throw new TaskServiceException("Failed to get task statistics: " + e.getMessage(), e);
        }
    }

    /**
     * Validate task data
     * @param task the task to validate
     * @throws TaskValidationException if validation fails
     */
    private void validateTask(Task task) throws TaskValidationException {
        if (task == null) {
            throw new TaskValidationException("Task cannot be null");
        }
        
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new TaskValidationException("Task title is required");
        }
        
        if (task.getTitle().length() > 255) {
            throw new TaskValidationException("Task title cannot exceed 255 characters");
        }
        
        if (task.getDescription() != null && task.getDescription().length() > 1000) {
            throw new TaskValidationException("Task description cannot exceed 1000 characters");
        }
        
        if (task.getStatus() == null) {
            throw new TaskValidationException("Task status is required");
        }
        
        if (task.getPriority() == null) {
            throw new TaskValidationException("Task priority is required");
        }
        
        if (task.getDueDate() != null && task.getDueDate().isBefore(LocalDate.now().minusYears(1))) {
            throw new TaskValidationException("Due date cannot be more than 1 year in the past");
        }
    }

    /**
     * Inner class for task statistics
     */
    public static class TaskStatistics {
        private final long totalTasks;
        private final long completedTasks;
        private final long pendingTasks;
        private final long inProgressTasks;
        private final long overdueTasks;

        public TaskStatistics(long totalTasks, long completedTasks, long pendingTasks, 
                            long inProgressTasks, long overdueTasks) {
            this.totalTasks = totalTasks;
            this.completedTasks = completedTasks;
            this.pendingTasks = pendingTasks;
            this.inProgressTasks = inProgressTasks;
            this.overdueTasks = overdueTasks;
        }

        public long getTotalTasks() { return totalTasks; }
        public long getCompletedTasks() { return completedTasks; }
        public long getPendingTasks() { return pendingTasks; }
        public long getInProgressTasks() { return inProgressTasks; }
        public long getOverdueTasks() { return overdueTasks; }
        
        public double getCompletionRate() {
            return totalTasks > 0 ? (double) completedTasks / totalTasks * 100 : 0;
        }
    }
}
