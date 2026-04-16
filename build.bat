@echo off
REM Novel CRUD Application Build Script (Windows)

echo Checking Java installation...
java -version

if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo Maven not found. Please install Maven from https://maven.apache.org/install.html
    exit /b 1
)

echo Building Novel CRUD Application...
call mvn clean package

if %ERRORLEVEL% == 0 (
    echo.
    echo Build successful!
    echo Run the application with: java -jar target\novel-crud-app-1.0.0.jar
    echo Or use: mvn spring-boot:run
) else (
    echo Build failed!
    exit /b 1
)
