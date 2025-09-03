@echo off
echo ========================================
echo Multi-Threaded Java Application Runner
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

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven and try again
    pause
    exit /b 1
)

echo Building the application...
call mvn clean compile -q

if %errorlevel% neq 0 (
    echo ERROR: Build failed
    pause
    exit /b 1
)

echo.
echo ========================================
echo Choose an application to run:
echo ========================================
echo 1. Multi-Threaded Task Processor (Default: 4 threads, 10 tasks)
echo 2. Producer-Consumer Demo (Default: 3 producers, 2 consumers)
echo 3. Thread-Safe Counter Demo
echo 4. Custom Task Processor (with parameters)
echo 5. Custom Producer-Consumer (with parameters)
echo.

set /p choice="Enter your choice (1-5): "

if "%choice%"=="1" (
    echo.
    echo Running Multi-Threaded Task Processor...
    echo ========================================
    call mvn exec:java -Dexec.mainClass="com.taskmanager.MultiThreadedTaskProcessor" -q
) else if "%choice%"=="2" (
    echo.
    echo Running Producer-Consumer Demo...
    echo ========================================
    call mvn exec:java -Dexec.mainClass="com.taskmanager.ProducerConsumerDemo" -q
) else if "%choice%"=="3" (
    echo.
    echo Running Thread-Safe Counter Demo...
    echo ========================================
    call mvn exec:java -Dexec.mainClass="com.taskmanager.ThreadSafeCounterDemo" -q
) else if "%choice%"=="4" (
    echo.
    set /p threads="Enter number of threads (default 4): "
    set /p tasks="Enter number of tasks (default 10): "
    if "%threads%"=="" set threads=4
    if "%tasks%"=="" set tasks=10
    echo Running Task Processor with %threads% threads and %tasks% tasks...
    echo ========================================
    call mvn exec:java -Dexec.mainClass="com.taskmanager.MultiThreadedTaskProcessor" -Dexec.args="%threads% %tasks%" -q
) else if "%choice%"=="5" (
    echo.
    set /p capacity="Enter queue capacity (default 10): "
    set /p producers="Enter number of producers (default 3): "
    set /p consumers="Enter number of consumers (default 2): "
    set /p items="Enter items per producer (default 5): "
    if "%capacity%"=="" set capacity=10
    if "%producers%"=="" set producers=3
    if "%consumers%"=="" set consumers=2
    if "%items%"=="" set items=5
    echo Running Producer-Consumer with capacity %capacity%, %producers% producers, %consumers% consumers, %items% items each...
    echo ========================================
    call mvn exec:java -Dexec.mainClass="com.taskmanager.ProducerConsumerDemo" -Dexec.args="%capacity% %producers% %consumers% %items%" -q
) else (
    echo Invalid choice. Running default Task Processor...
    echo ========================================
    call mvn exec:java -Dexec.mainClass="com.taskmanager.MultiThreadedTaskProcessor" -q
)

echo.
echo ========================================
echo Application completed!
echo ========================================
pause
