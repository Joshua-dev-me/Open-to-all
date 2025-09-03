# Task Manager App

A desktop-based task management system built with Java, JDBC, and MySQL. This application provides a comprehensive solution for managing tasks with CRUD operations, validation, and a modern GUI interface.

## Features

- **Task Management**: Create, read, update, and delete tasks
- **Task Properties**: Title, description, status, priority, and due date
- **Status Tracking**: Pending, In Progress, and Completed states
- **Priority Levels**: Low, Medium, and High priorities
- **Due Date Management**: Track task deadlines with overdue detection
- **Statistics Dashboard**: View task completion rates and counts
- **Input Validation**: Comprehensive validation for all task fields
- **Modern GUI**: User-friendly Swing-based interface
- **Database Integration**: MySQL database with JDBC connectivity

## Technology Stack

- **Java 11**: Core programming language
- **Swing**: GUI framework
- **JDBC**: Database connectivity
- **MySQL**: Database management system
- **Maven**: Build and dependency management
- **JUnit 5**: Unit testing framework
- **Mockito**: Mocking framework for tests

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── taskmanager/
│   │           ├── TaskManagerApp.java          # Main application entry point
│   │           ├── model/
│   │           │   ├── Task.java               # Task entity class
│   │           │   ├── TaskStatus.java         # Task status enum
│   │           │   └── TaskPriority.java       # Task priority enum
│   │           ├── dao/
│   │           │   └── TaskDAO.java            # Data Access Object
│   │           ├── service/
│   │           │   ├── TaskService.java        # Business logic layer
│   │           │   ├── TaskServiceException.java
│   │           │   └── TaskValidationException.java
│   │           ├── ui/
│   │           │   └── TaskManagerGUI.java     # GUI interface
│   │           └── util/
│   │               └── DatabaseConnection.java # Database utilities
│   └── resources/
│       ├── database.properties                # Database configuration
│       └── schema.sql                         # Database schema
└── test/
    └── java/
        └── com/
            └── taskmanager/
                └── service/
                    └── TaskServiceTest.java    # Unit tests
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher

## Installation and Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd task-manager-app
```

### 2. Database Setup

1. Install and start MySQL server
2. Create a database user (optional, can use root)
3. Update database configuration in `src/main/resources/database.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/taskmanager
db.username=your_username
db.password=your_password
```

4. Create the database and tables by running the SQL script:

```sql
-- Run the contents of src/main/resources/schema.sql in MySQL
```

Or execute the schema file directly:

```bash
mysql -u your_username -p < src/main/resources/schema.sql
```

### 3. Build the Application

```bash
mvn clean compile
```

### 4. Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.taskmanager.TaskManagerApp"
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/task-manager-app-1.0.0.jar
```

## Usage

### Main Interface

The application provides a comprehensive GUI with the following components:

1. **Task List**: Displays all tasks in a table format
2. **Task Details Form**: Input fields for creating/editing tasks
3. **Action Buttons**: Add, Update, Delete, Clear, and Refresh operations
4. **Statistics Panel**: Shows task counts and completion rates

### Creating a Task

1. Fill in the task details in the form panel:
   - **Title**: Required field (max 255 characters)
   - **Description**: Optional field (max 1000 characters)
   - **Status**: Select from Pending, In Progress, or Completed
   - **Priority**: Select from Low, Medium, or High
   - **Due Date**: Optional date field (format: yyyy-MM-dd)
2. Click "Add Task" to create the task

### Updating a Task

1. Select a task from the task list
2. Modify the details in the form panel
3. Click "Update Task" to save changes

### Deleting a Task

1. Select a task from the task list
2. Click "Delete Task"
3. Confirm the deletion in the dialog

### Task Statistics

The statistics panel shows:
- Total number of tasks
- Number of completed tasks
- Number of pending tasks
- Number of in-progress tasks
- Number of overdue tasks
- Overall completion rate

## Database Schema

The application uses a single `tasks` table with the following structure:

```sql
CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED') DEFAULT 'PENDING',
    priority ENUM('LOW', 'MEDIUM', 'HIGH') DEFAULT 'MEDIUM',
    due_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

## Testing

Run the unit tests:

```bash
mvn test
```

The test suite includes:
- Task validation tests
- Service layer tests
- Error handling tests
- Database operation tests (mocked)

## Architecture

The application follows a layered architecture:

1. **Presentation Layer**: Swing GUI components
2. **Service Layer**: Business logic and validation
3. **Data Access Layer**: JDBC operations and database interactions
4. **Model Layer**: Entity classes and enums

### Design Patterns Used

- **DAO Pattern**: Data Access Object for database operations
- **Service Layer Pattern**: Business logic separation
- **MVC Pattern**: Model-View-Controller separation
- **Singleton Pattern**: Database connection management

## Error Handling

The application includes comprehensive error handling:

- **Validation Errors**: Input validation with user-friendly messages
- **Database Errors**: Connection and SQL operation error handling
- **Service Errors**: Business logic error propagation
- **GUI Errors**: User interface error display

## Configuration

### Database Configuration

Edit `src/main/resources/database.properties`:

```properties
# Database Configuration
db.url=jdbc:mysql://localhost:3306/taskmanager
db.username=root
db.password=your_password
db.driver=com.mysql.cj.jdbc.Driver

# Connection Pool Settings
db.pool.initialSize=5
db.pool.maxActive=20
db.pool.maxIdle=10
db.pool.minIdle=5
```

## Troubleshooting

### Common Issues

1. **Database Connection Failed**
   - Verify MySQL server is running
   - Check database credentials in `database.properties`
   - Ensure the `taskmanager` database exists

2. **Application Won't Start**
   - Verify Java 11+ is installed
   - Check Maven dependencies are resolved
   - Review console output for error messages

3. **GUI Issues**
   - Ensure system supports Swing
   - Check for display/graphics driver issues

### Logs

Application logs are displayed in the console. For production deployment, consider implementing proper logging with Log4j or similar.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Future Enhancements

- User authentication and authorization
- Task categories and tags
- File attachments for tasks
- Email notifications for due dates
- Export/import functionality
- Mobile app companion
- REST API for web integration
- Advanced reporting and analytics
