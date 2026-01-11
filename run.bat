@echo off
echo ========================================
echo Bypass ATM Access System
echo ========================================
echo.

REM Check if Maven is available
where mvn >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo Maven found. Building and running...
    call mvn clean compile exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
) else (
    echo Maven not found in PATH.
    echo.
    echo Please choose an option:
    echo 1. Install Maven and add to PATH
    echo 2. Use an IDE (IntelliJ IDEA, Eclipse, NetBeans)
    echo 3. See SETUP_INSTRUCTIONS.md for details
    echo.
    pause
    exit /b 1
)

pause

