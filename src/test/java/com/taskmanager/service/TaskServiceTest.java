package com.taskmanager.service;

import com.taskmanager.dao.TaskDAO;
import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TaskService
 */
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskDAO taskDAO;

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(taskDAO);
    }

    @Test
    void createTask_ValidTask_ReturnsCreatedTask() throws Exception {
        // Arrange
        Task task = new Task("Test Task", "Test Description");
        Task expectedTask = new Task("Test Task", "Test Description");
        expectedTask.setId(1);

        when(taskDAO.create(any(Task.class))).thenReturn(expectedTask);

        // Act
        Task result = taskService.createTask(task);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Test Task", result.getTitle());
        verify(taskDAO).create(task);
    }

    @Test
    void createTask_NullTask_ThrowsValidationException() {
        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.createTask(null));
        assertEquals("Task cannot be null", exception.getMessage());
    }

    @Test
    void createTask_EmptyTitle_ThrowsValidationException() {
        // Arrange
        Task task = new Task("", "Test Description");

        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.createTask(task));
        assertEquals("Task title is required", exception.getMessage());
    }

    @Test
    void createTask_TitleTooLong_ThrowsValidationException() {
        // Arrange
        String longTitle = "a".repeat(256);
        Task task = new Task(longTitle, "Test Description");

        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.createTask(task));
        assertEquals("Task title cannot exceed 255 characters", exception.getMessage());
    }

    @Test
    void createTask_DescriptionTooLong_ThrowsValidationException() {
        // Arrange
        String longDescription = "a".repeat(1001);
        Task task = new Task("Test Task", longDescription);

        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.createTask(task));
        assertEquals("Task description cannot exceed 1000 characters", exception.getMessage());
    }

    @Test
    void createTask_InvalidDueDate_ThrowsValidationException() {
        // Arrange
        LocalDate pastDate = LocalDate.now().minusYears(2);
        Task task = new Task("Test Task", "Test Description", TaskStatus.PENDING, 
                           TaskPriority.MEDIUM, pastDate);

        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.createTask(task));
        assertEquals("Due date cannot be more than 1 year in the past", exception.getMessage());
    }

    @Test
    void createTask_DatabaseError_ThrowsServiceException() throws Exception {
        // Arrange
        Task task = new Task("Test Task", "Test Description");
        when(taskDAO.create(any(Task.class))).thenThrow(new SQLException("Database error"));

        // Act & Assert
        TaskServiceException exception = assertThrows(TaskServiceException.class,
            () -> taskService.createTask(task));
        assertTrue(exception.getMessage().contains("Failed to create task"));
        assertTrue(exception.getMessage().contains("Database error"));
    }

    @Test
    void updateTask_ValidTask_ReturnsTrue() throws Exception {
        // Arrange
        Task task = new Task("Updated Task", "Updated Description");
        task.setId(1);
        when(taskDAO.update(any(Task.class))).thenReturn(true);

        // Act
        boolean result = taskService.updateTask(task);

        // Assert
        assertTrue(result);
        verify(taskDAO).update(task);
    }

    @Test
    void updateTask_InvalidId_ThrowsValidationException() {
        // Arrange
        Task task = new Task("Test Task", "Test Description");
        task.setId(0);

        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.updateTask(task));
        assertEquals("Task ID must be greater than 0", exception.getMessage());
    }

    @Test
    void deleteTask_ValidId_ReturnsTrue() throws Exception {
        // Arrange
        when(taskDAO.delete(1)).thenReturn(true);

        // Act
        boolean result = taskService.deleteTask(1);

        // Assert
        assertTrue(result);
        verify(taskDAO).delete(1);
    }

    @Test
    void deleteTask_InvalidId_ThrowsValidationException() {
        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.deleteTask(0));
        assertEquals("Task ID must be greater than 0", exception.getMessage());
    }

    @Test
    void getTasksByStatus_ValidStatus_ReturnsTasks() throws Exception {
        // Arrange
        Task task1 = new Task("Task 1", "Description 1");
        Task task2 = new Task("Task 2", "Description 2");
        List<Task> expectedTasks = Arrays.asList(task1, task2);
        when(taskDAO.findByStatus(TaskStatus.PENDING)).thenReturn(expectedTasks);

        // Act
        List<Task> result = taskService.getTasksByStatus(TaskStatus.PENDING);

        // Assert
        assertEquals(2, result.size());
        assertEquals(expectedTasks, result);
        verify(taskDAO).findByStatus(TaskStatus.PENDING);
    }

    @Test
    void getTasksByStatus_NullStatus_ThrowsValidationException() {
        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.getTasksByStatus(null));
        assertEquals("Status cannot be null", exception.getMessage());
    }

    @Test
    void getTasksByPriority_ValidPriority_ReturnsTasks() throws Exception {
        // Arrange
        Task task1 = new Task("Task 1", "Description 1");
        List<Task> expectedTasks = Arrays.asList(task1);
        when(taskDAO.findByPriority(TaskPriority.HIGH)).thenReturn(expectedTasks);

        // Act
        List<Task> result = taskService.getTasksByPriority(TaskPriority.HIGH);

        // Assert
        assertEquals(1, result.size());
        assertEquals(expectedTasks, result);
        verify(taskDAO).findByPriority(TaskPriority.HIGH);
    }

    @Test
    void getTasksByPriority_NullPriority_ThrowsValidationException() {
        // Act & Assert
        TaskValidationException exception = assertThrows(TaskValidationException.class,
            () -> taskService.getTasksByPriority(null));
        assertEquals("Priority cannot be null", exception.getMessage());
    }

    @Test
    void markTaskAsCompleted_ValidId_ReturnsTrue() throws Exception {
        // Arrange
        Task task = new Task("Test Task", "Test Description");
        task.setId(1);
        when(taskDAO.findById(1)).thenReturn(Optional.of(task));
        when(taskDAO.update(any(Task.class))).thenReturn(true);

        // Act
        boolean result = taskService.markTaskAsCompleted(1);

        // Assert
        assertTrue(result);
        verify(taskDAO).findById(1);
        verify(taskDAO).update(any(Task.class));
    }

    @Test
    void markTaskAsCompleted_TaskNotFound_ReturnsFalse() throws Exception {
        // Arrange
        when(taskDAO.findById(1)).thenReturn(Optional.empty());

        // Act
        boolean result = taskService.markTaskAsCompleted(1);

        // Assert
        assertFalse(result);
        verify(taskDAO).findById(1);
        verify(taskDAO, never()).update(any(Task.class));
    }

    @Test
    void getTaskStatistics_ReturnsCorrectStatistics() throws Exception {
        // Arrange
        Task task1 = new Task("Task 1", "Description 1");
        task1.setStatus(TaskStatus.COMPLETED);
        Task task2 = new Task("Task 2", "Description 2");
        task2.setStatus(TaskStatus.PENDING);
        Task task3 = new Task("Task 3", "Description 3");
        task3.setStatus(TaskStatus.IN_PROGRESS);
        task3.setDueDate(LocalDate.now().minusDays(1));

        List<Task> allTasks = Arrays.asList(task1, task2, task3);
        List<Task> overdueTasks = Arrays.asList(task3);

        when(taskDAO.findAll()).thenReturn(allTasks);
        when(taskDAO.findOverdueTasks()).thenReturn(overdueTasks);

        // Act
        TaskService.TaskStatistics stats = taskService.getTaskStatistics();

        // Assert
        assertEquals(3, stats.getTotalTasks());
        assertEquals(1, stats.getCompletedTasks());
        assertEquals(1, stats.getPendingTasks());
        assertEquals(1, stats.getInProgressTasks());
        assertEquals(1, stats.getOverdueTasks());
        assertEquals(33.3, stats.getCompletionRate(), 0.1);
    }
}
