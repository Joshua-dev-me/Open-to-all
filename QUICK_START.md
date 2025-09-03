# Task Manager App - Quick Start Guide

## 🚀 Quick Start (5 minutes)

### Option 1: Demo Mode (No Database Required)
```bash
# Run the simple demo version
.\simple-run.bat
```

### Option 2: Full Application (Requires MySQL)

#### Step 1: Install MySQL
- Download from: https://dev.mysql.com/downloads/installer/
- Or use XAMPP: https://www.apachefriends.org/

#### Step 2: Set Up Database
1. Open MySQL Command Line or MySQL Workbench
2. Run the SQL script: `setup-database.sql`
3. Or copy-paste the contents of `src/main/resources/schema.sql`

#### Step 3: Configure Database
1. Edit `src/main/resources/database.properties`
2. Update the password: `db.password=your_actual_mysql_password`

#### Step 4: Run Complete Setup
```bash
# Download dependencies and compile
.\complete-setup.bat

# Run the full application
.\run-complete.bat
```

## 📁 Project Structure
```
Task Manager App/
├── src/main/java/com/taskmanager/     # Source code
├── src/main/resources/                # Configuration files
├── lib/                              # JAR dependencies
├── target/classes/                   # Compiled classes
├── *.bat                            # Windows batch scripts
└── *.sql                            # Database setup scripts
```

## 🔧 Troubleshooting

### Java Issues
- Ensure Java 8+ is installed: `java -version`
- If Maven is not found, use the batch scripts instead

### Database Issues
- Check MySQL is running: `mysql --version`
- Verify database exists: `SHOW DATABASES;`
- Check credentials in `database.properties`

### Compilation Issues
- Run `complete-setup.bat` to recompile
- Check for missing dependencies in `lib/` folder

## 📋 Features
- ✅ Create, Read, Update, Delete tasks
- ✅ Task status tracking (Pending, In Progress, Completed)
- ✅ Priority levels (Low, Medium, High)
- ✅ Due date management
- ✅ Statistics dashboard
- ✅ Input validation
- ✅ Modern GUI interface

## 🎯 Next Steps
1. Try the demo mode first
2. Install MySQL for full functionality
3. Customize the application as needed
4. Add more features or integrate with other systems

## 📞 Support
If you encounter issues:
1. Check the troubleshooting section above
2. Verify all prerequisites are installed
3. Check the console output for error messages
4. Ensure database connection is working
