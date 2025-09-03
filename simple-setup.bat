@echo off
echo Setting up Simple Task Manager App...

REM Create classpath (without MySQL connector for now)
set CLASSPATH=target\classes

REM Compile basic Java files
echo Compiling basic Java files...
javac -d target\classes src\main\java\com\taskmanager\model\*.java
javac -d target\classes src\main\java\com\taskmanager\util\MockDatabaseConnection.java
javac -d target\classes src\main\java\com\taskmanager\SimpleTaskManagerApp.java

echo Compilation complete!
echo.
echo To run the simple app, use: simple-run.bat
pause

