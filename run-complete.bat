@echo off
echo Starting Task Manager App (Complete Version)...

REM Set classpath
set CLASSPATH=lib\mysql-connector-java-8.0.33.jar;target\classes

REM Run the complete application
java -cp %CLASSPATH% com.taskmanager.TaskManagerApp

pause
