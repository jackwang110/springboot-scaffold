@echo off
REM Quick Startup Script for SpringBoot Multi-Module Project

echo ========================================
echo  SpringBoot Multi-Module Project
echo  Quick Startup Script
echo ========================================
echo.

REM Check Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed or not in PATH
    echo Please install JDK 17 or higher
    pause
    exit /b 1
)

REM Check Maven
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed or not in PATH
    echo Please install Maven 3.9 or higher
    pause
    exit /b 1
)

echo [INFO] Java and Maven are available
echo.

REM Clean and build
echo [INFO] Building project...
cd %~dp0
call mvn clean install -DskipTests

if %errorlevel% neq 0 (
    echo [ERROR] Build failed
    pause
    exit /b 1
)

echo.
echo [SUCCESS] Build completed successfully
echo.

REM Run application
echo [INFO] Starting application...
echo [INFO] Access URLs:
echo   - API: http://localhost:8080
echo   - Swagger UI: http://localhost:8080/swagger-ui.html
echo   - Druid Monitor: http://localhost:8080/druid/
echo.
echo Press Ctrl+C to stop the application
echo.

cd project-api
call mvn spring-boot:run

pause
