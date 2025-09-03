@echo off
echo Starting Simple Task Manager App...

REM Set classpath
set CLASSPATH=target\classes

REM Run the simple application
java -cp %CLASSPATH% com.taskmanager.SimpleTaskManagerApp

pause

