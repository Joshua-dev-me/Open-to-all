@echo off
echo Setting up Task Manager App...

REM Download MySQL Connector
echo Downloading MySQL Connector...
powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar' -OutFile 'lib\mysql-connector-java-8.0.33.jar'"

REM Create classpath
set CLASSPATH=lib\mysql-connector-java-8.0.33.jar;target\classes

REM Compile Java files
echo Compiling Java files...
javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\model\*.java
javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\util\*.java
javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\dao\*.java
javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\service\*.java
javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\ui\*.java
javac -cp %CLASSPATH% -d target\classes src\main\java\com\taskmanager\*.java

echo Compilation complete!
echo.
echo To run the application, use: run.bat
pause

