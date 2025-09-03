@echo off
echo Downloading MySQL Connector...

REM Try different URLs for MySQL connector
echo Trying official MySQL site...
powershell -Command "try { Invoke-WebRequest -Uri 'https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-java-8.0.33.jar' -OutFile 'lib\mysql-connector-java-8.0.33.jar' } catch { Write-Host 'Official site failed, trying alternative...' }"

REM If that fails, try Maven Central
if not exist "lib\mysql-connector-java-8.0.33.jar" (
    echo Trying Maven Central...
    powershell -Command "try { Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar' -OutFile 'lib\mysql-connector-java-8.0.33.jar' } catch { Write-Host 'Maven Central failed, trying GitHub...' }"
)

REM If that fails, try GitHub
if not exist "lib\mysql-connector-java-8.0.33.jar" (
    echo Trying GitHub...
    powershell -Command "try { Invoke-WebRequest -Uri 'https://github.com/mysql/mysql-connector-j/releases/download/8.0.33/mysql-connector-j-8.0.33.jar' -OutFile 'lib\mysql-connector-java-8.0.33.jar' } catch { Write-Host 'All download attempts failed. Please download manually.' }"
)

if exist "lib\mysql-connector-java-8.0.33.jar" (
    echo MySQL Connector downloaded successfully!
) else (
    echo Failed to download MySQL Connector automatically.
    echo Please download it manually from: https://dev.mysql.com/downloads/connector/j/
    echo And place it in the lib folder.
)

pause
