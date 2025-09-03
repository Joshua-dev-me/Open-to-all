@echo off
echo ========================================
echo Quick Multi-Threaded Java Setup
echo ========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 8 or higher and try again
    pause
    exit /b 1
)

echo Java version:
java -version
echo.

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven and try again
    pause
    exit /b 1
)

echo Maven version:
mvn -version
echo.

echo ========================================
echo Building Multi-Threaded Application...
echo ========================================

call mvn clean compile -q

if %errorlevel% neq 0 (
    echo ERROR: Build failed
    echo Please check the error messages above
    pause
    exit /b 1
)

echo Build successful!
echo.

echo ========================================
echo Creating JAR file...
echo ========================================

call mvn package -q

if %errorlevel% neq 0 (
    echo ERROR: Package failed
    echo Please check the error messages above
    pause
    exit /b 1
)

echo Package successful!
echo.

echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo Available applications:
echo 1. Multi-Threaded Task Processor
echo 2. Producer-Consumer Demo  
echo 3. Thread-Safe Counter Demo
echo.
echo To run applications:
echo - Use: run-multithreaded.bat
echo - Or: java -jar target/task-manager-app-1.0.0.jar
echo - Or: mvn exec:java -Dexec.mainClass="com.taskmanager.MultiThreadedTaskProcessor"
echo.
echo JAR file created: target/task-manager-app-1.0.0.jar
echo.

pause
