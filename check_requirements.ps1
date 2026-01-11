# Requirements Check Script for Bypass ATM System
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Bypass ATM System - Requirements Check" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$allGood = $true

# Check Java
Write-Host "1. Java JDK: " -NoNewline
try {
    $javaVersion = java -version 2>&1 | Select-String "version" | Select-Object -First 1
    Write-Host "✅ INSTALLED" -ForegroundColor Green
    Write-Host "   $javaVersion" -ForegroundColor Gray
} catch {
    Write-Host "❌ NOT FOUND" -ForegroundColor Red
    $allGood = $false
    Write-Host "   Download from: https://www.oracle.com/java/technologies/downloads/" -ForegroundColor Yellow
}

Write-Host ""

# Check Maven
Write-Host "2. Apache Maven: " -NoNewline
try {
    $mvnVersion = mvn -version 2>&1 | Select-Object -First 1
    Write-Host "✅ INSTALLED" -ForegroundColor Green
    Write-Host "   $mvnVersion" -ForegroundColor Gray
} catch {
    Write-Host "⚠️  NOT IN PATH" -ForegroundColor Yellow
    Write-Host "   Maven may be installed but not in PATH" -ForegroundColor Gray
    Write-Host "   Add Maven bin folder to System PATH and restart terminal" -ForegroundColor Yellow
    Write-Host "   OR use an IDE (IntelliJ IDEA/Eclipse)" -ForegroundColor Yellow
}

Write-Host ""

# Check MySQL
Write-Host "3. MySQL Server: " -NoNewline
$mysqlServices = Get-Service | Where-Object { $_.Name -like "*mysql*" } -ErrorAction SilentlyContinue
if ($mysqlServices) {
    Write-Host "✅ SERVICE FOUND" -ForegroundColor Green
    $mysqlServices | ForEach-Object {
        $statusColor = if ($_.Status -eq "Running") { "Green" } else { "Yellow" }
        Write-Host "   Service: $($_.Name) - Status: $($_.Status)" -ForegroundColor $statusColor
    }
} else {
    Write-Host "❓ NOT FOUND" -ForegroundColor Yellow
    Write-Host "   MySQL may not be installed, or service has different name" -ForegroundColor Gray
    Write-Host "   Download from: https://dev.mysql.com/downloads/installer/" -ForegroundColor Yellow
    Write-Host "   OR check if MySQL Workbench is installed" -ForegroundColor Yellow
}

Write-Host ""

# Check MySQL Command Line
Write-Host "4. MySQL Command Line: " -NoNewline
try {
    $mysqlVersion = mysql --version 2>&1
    Write-Host "✅ INSTALLED" -ForegroundColor Green
    Write-Host "   $mysqlVersion" -ForegroundColor Gray
} catch {
    Write-Host "⚠️  NOT IN PATH" -ForegroundColor Yellow
    Write-Host "   You can use MySQL Workbench instead" -ForegroundColor Gray
}

Write-Host ""

# Summary
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  SUMMARY" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

if ($allGood) {
    Write-Host "✅ Java is ready!" -ForegroundColor Green
} else {
    Write-Host "❌ Java needs to be installed" -ForegroundColor Red
}

Write-Host ""
Write-Host "📋 NEXT STEPS:" -ForegroundColor Yellow
Write-Host "1. Fix Maven PATH (or use IDE)" -ForegroundColor White
Write-Host "2. Install/Verify MySQL is running" -ForegroundColor White
Write-Host "3. Set up database (run Database/schema.sql)" -ForegroundColor White
Write-Host "4. Build and run the project" -ForegroundColor White
Write-Host ""
Write-Host "See INSTALLATION_CHECKLIST.md for details" -ForegroundColor Cyan
Write-Host ""

