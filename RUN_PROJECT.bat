@echo off
echo ========================================
echo Bypass ATM Access System - Run Script
echo ========================================
echo.

echo Step 1: Setting up database...
echo Please ensure MySQL is running and execute:
echo    mysql -u root -p < Database\schema.sql
echo    mysql -u root -p < Database\sample_data.sql
echo.
pause

echo Step 2: Building project with Maven...
call mvn clean compile
if errorlevel 1 (
    echo Maven build failed. Please install Maven or use an IDE.
    pause
    exit /b 1
)

echo Step 3: Running application...
call mvn exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
pause

