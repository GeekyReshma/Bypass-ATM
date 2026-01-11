# Maven Installation Check Script
Write-Host "=== Checking Maven Installation ===" -ForegroundColor Cyan
Write-Host ""

# Check if mvn is in PATH
$mvnInPath = Get-Command mvn -ErrorAction SilentlyContinue
if ($mvnInPath) {
    Write-Host "✅ Maven found in PATH!" -ForegroundColor Green
    mvn -version
} else {
    Write-Host "❌ Maven not found in PATH" -ForegroundColor Red
    Write-Host ""
    Write-Host "Checking common installation locations..." -ForegroundColor Yellow
    
    $locations = @(
        "C:\Program Files\Apache\maven\bin\mvn.cmd",
        "C:\apache-maven\bin\mvn.cmd",
        "$env:ProgramFiles(x86)\Apache\maven\bin\mvn.cmd",
        "$env:USERPROFILE\apache-maven\bin\mvn.cmd"
    )
    
    $found = $false
    foreach ($loc in $locations) {
        if (Test-Path $loc) {
            Write-Host "✅ Found Maven at: $loc" -ForegroundColor Green
            & $loc -version
            $found = $true
            break
        }
    }
    
    if (-not $found) {
        Write-Host ""
        Write-Host "❌ Maven not found in common locations" -ForegroundColor Red
        Write-Host ""
        Write-Host "Please:" -ForegroundColor Yellow
        Write-Host "1. Close and restart this PowerShell window (after adding Maven to PATH)"
        Write-Host "2. OR tell me where Maven was installed"
        Write-Host "3. OR verify Maven installation completed successfully"
    }
}

Write-Host ""
Write-Host "Press any key to continue..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")

