@echo off
REM Build Script for SpringBoot Multi-Module Project

echo ========================================
echo  Building SpringBoot Multi-Module Project
echo ========================================
echo.

cd %~dp0

REM Clean
echo [INFO] Cleaning project...
call mvn clean
echo.

REM Install
echo [INFO] Installing dependencies...
call mvn install -DskipTests
echo.

if %errorlevel% equ 0 (
    echo [SUCCESS] Build completed successfully!
    echo.
    echo Built artifacts are in:
    echo   - project-api/target/project-api-1.0.0-SNAPSHOT.jar
    echo.
    echo To run the application:
    echo   cd project-api
    echo   mvn spring-boot:run
    echo.
) else (
    echo [ERROR] Build failed!
    exit /b 1
)

pause
