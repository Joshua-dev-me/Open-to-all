package com.taskmanager.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

import com.taskmanager.model.Task;
import com.taskmanager.model.TaskPriority;
import com.taskmanager.model.TaskStatus;
import com.taskmanager.service.TaskService;
import com.taskmanager.service.TaskServiceException;
import com.taskmanager.service.TaskValidationException;

/**
 * Main GUI class for the Task Manager application
 */
public class TaskManagerGUI extends JFrame {
    private final TaskService taskService;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<TaskStatus> statusComboBox;
    private JComboBox<TaskPriority> priorityComboBox;
    private JFormattedTextField dueDateField;
    private JLabel statisticsLabel;

    public TaskManagerGUI() {
        this.taskService = new TaskService();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadTasks();
        updateStatistics();
    }

    private void initializeComponents() {
        setTitle("Task Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Initialize table
        String[] columnNames = {"ID", "Title", "Description", "Status", "Priority", "Due Date", "Created", "Updated"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        taskTable = new JTable(tableModel);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.getTableHeader().setReorderingAllowed(false);

        // Initialize form fields
        titleField = new JTextField(20);
        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        
        statusComboBox = new JComboBox<>(TaskStatus.values());
        priorityComboBox = new JComboBox<>(TaskPriority.values());
        
        dueDateField = new JFormattedTextField(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        dueDateField.setColumns(10);
        
        statisticsLabel = new JLabel("Statistics: Loading...");
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // Create main panels
        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel formPanel = createFormPanel();
        JPanel buttonPanel = createButtonPanel();
        JPanel statisticsPanel = createStatisticsPanel();

        // Add components to main panel
        mainPanel.add(createTaskListPanel(), BorderLayout.CENTER);
        mainPanel.add(formPanel, BorderLayout.EAST);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.add(statisticsPanel, BorderLayout.NORTH);

        add(mainPanel);
    }

    private JPanel createTaskListPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Task List"));
        
        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Task Details"));
        panel.setPreferredSize(new Dimension(300, 400));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Title
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        panel.add(titleField, gbc);

        // Description
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(descriptionArea), gbc);

        // Status
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        panel.add(statusComboBox, gbc);

        // Priority
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Priority:"), gbc);
        gbc.gridx = 1;
        panel.add(priorityComboBox, gbc);

        // Due Date
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Due Date:"), gbc);
        gbc.gridx = 1;
        panel.add(dueDateField, gbc);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("Add Task");
        JButton updateButton = new JButton("Update Task");
        JButton deleteButton = new JButton("Delete Task");
        JButton clearButton = new JButton("Clear Form");
        JButton refreshButton = new JButton("Refresh");

        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(clearButton);
        panel.add(refreshButton);

        return panel;
    }

    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(statisticsLabel);
        return panel;
    }

    private void setupEventHandlers() {
        // Add Task button
        JButton addButton = (JButton) ((JPanel) ((JPanel) getContentPane().getComponent(0)).getComponent(2)).getComponent(0);
        addButton.addActionListener(e -> addTask());

        // Update Task button
        JButton updateButton = (JButton) ((JPanel) ((JPanel) getContentPane().getComponent(0)).getComponent(2)).getComponent(1);
        updateButton.addActionListener(e -> updateTask());

        // Delete Task button
        JButton deleteButton = (JButton) ((JPanel) ((JPanel) getContentPane().getComponent(0)).getComponent(2)).getComponent(2);
        deleteButton.addActionListener(e -> deleteTask());

        // Clear Form button
        JButton clearButton = (JButton) ((JPanel) ((JPanel) getContentPane().getComponent(0)).getComponent(2)).getComponent(3);
        clearButton.addActionListener(e -> clearForm());

        // Refresh button
        JButton refreshButton = (JButton) ((JPanel) ((JPanel) getContentPane().getComponent(0)).getComponent(2)).getComponent(4);
        refreshButton.addActionListener(e -> {
            loadTasks();
            updateStatistics();
        });

        // Table selection listener
        taskTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedTaskToForm();
            }
        });
    }

    private void addTask() {
        try {
            Task task = createTaskFromForm();
            taskService.createTask(task);
            loadTasks();
            updateStatistics();
            clearForm();
            showMessage("Task added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (TaskValidationException | TaskServiceException ex) {
            showMessage("Error adding task: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a task to update.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int taskId = (Integer) tableModel.getValueAt(selectedRow, 0);
            Task task = createTaskFromForm();
            task.setId(taskId);
            
            if (taskService.updateTask(task)) {
                loadTasks();
                updateStatistics();
                clearForm();
                showMessage("Task updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                showMessage("Failed to update task.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (TaskValidationException | TaskServiceException ex) {
            showMessage("Error updating task: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a task to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this task?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int taskId = (Integer) tableModel.getValueAt(selectedRow, 0);
                if (taskService.deleteTask(taskId)) {
                    loadTasks();
                    updateStatistics();
                    clearForm();
                    showMessage("Task deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    showMessage("Failed to delete task.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (TaskServiceException | TaskValidationException ex) {
                showMessage("Error deleting task: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        titleField.setText("");
        descriptionArea.setText("");
        statusComboBox.setSelectedItem(TaskStatus.PENDING);
        priorityComboBox.setSelectedItem(TaskPriority.MEDIUM);
        dueDateField.setText("");
        taskTable.clearSelection();
    }

    private void loadSelectedTaskToForm() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow != -1) {
            titleField.setText((String) tableModel.getValueAt(selectedRow, 1));
            descriptionArea.setText((String) tableModel.getValueAt(selectedRow, 2));
            statusComboBox.setSelectedItem(TaskStatus.fromString((String) tableModel.getValueAt(selectedRow, 3)));
            priorityComboBox.setSelectedItem(TaskPriority.fromString((String) tableModel.getValueAt(selectedRow, 4)));
            dueDateField.setText((String) tableModel.getValueAt(selectedRow, 5));
        }
    }

    private Task createTaskFromForm() throws TaskValidationException {
        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();
        TaskStatus status = (TaskStatus) statusComboBox.getSelectedItem();
        TaskPriority priority = (TaskPriority) priorityComboBox.getSelectedItem();
        
        LocalDate dueDate = null;
        String dueDateText = dueDateField.getText().trim();
        if (!dueDateText.isEmpty()) {
            try {
                dueDate = LocalDate.parse(dueDateText, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (Exception e) {
                throw new TaskValidationException("Invalid date format. Use yyyy-MM-dd");
            }
        }

        Task task = new Task(title, description, status, priority, dueDate);
        return task;
    }

    private void loadTasks() {
        try {
            List<Task> tasks = taskService.getAllTasks();
            tableModel.setRowCount(0);
            
            for (Task task : tasks) {
                Object[] row = {
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getStatus().getDisplayName(),
                    task.getPriority().getDisplayName(),
                    task.getDueDate() != null ? task.getDueDate().toString() : "",
                    task.getCreatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                    task.getUpdatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                };
                tableModel.addRow(row);
            }
        } catch (TaskServiceException ex) {
            showMessage("Error loading tasks: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStatistics() {
        try {
            TaskService.TaskStatistics stats = taskService.getTaskStatistics();
            String statsText = String.format(
                "Total: %d | Completed: %d | Pending: %d | In Progress: %d | Overdue: %d | Completion Rate: %.1f%%",
                stats.getTotalTasks(),
                stats.getCompletedTasks(),
                stats.getPendingTasks(),
                stats.getInProgressTasks(),
                stats.getOverdueTasks(),
                stats.getCompletionRate()
            );
            statisticsLabel.setText(statsText);
        } catch (TaskServiceException ex) {
            statisticsLabel.setText("Error loading statistics: " + ex.getMessage());
        }
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new TaskManagerGUI().setVisible(true);
        });
    }
}
