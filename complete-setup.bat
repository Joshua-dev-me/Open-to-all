@echo off
echo ========================================
echo    Task Manager App - Complete Setup
echo ========================================
echo.

REM Check if Java is available
echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 8 or higher
    pause
    exit /b 1
)

echo Java is available!
echo.

REM Create necessary directories
echo Creating directories...
if not exist "target\classes" mkdir target\classes
if not exist "lib" mkdir lib
echo.

REM Download MySQL Connector
echo Downloading MySQL Connector...
call download-mysql-connector.bat
echo.

REM Check if MySQL Connector was downloaded
if not exist "lib\mysql-connector-java-8.0.33.jar" (
    echo WARNING: MySQL Connector not found!
    echo The application will run in demo mode without database.
    echo To use the full features, please download the MySQL Connector manually.
    echo.
)

REM Compile the application
echo Compiling Task Manager App...
set CLASSPATH=lib\mysql-connector-java-8.0.33.jar;target\classes

REM Compile in order of dependencies
javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\model\*.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile model classes
    pause
    exit /b 1
)

javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\util\*.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile utility classes
    pause
    exit /b 1
)

javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\dao\*.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile DAO classes
    pause
    exit /b 1
)

javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\service\*.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile service classes
    pause
    exit /b 1
)

javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\ui\*.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile UI classes
    pause
    exit /b 1
)

javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\*.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile main classes
    pause
    exit /b 1
)

echo.
echo ========================================
echo    Compilation Successful!
echo ========================================
echo.
echo Next steps:
echo 1. Install MySQL if you haven't already
echo 2. Run setup-database.sql in MySQL
echo 3. Update database.properties with your MySQL credentials
echo 4. Run the application with: run-complete.bat
echo.
echo To run in demo mode (without database): simple-run.bat
echo.
pause
