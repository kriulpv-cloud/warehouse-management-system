# Test document generation with authentication
$baseUrl = "http://localhost:8080"

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "AUTOMATED TESTING: Document Generation" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# Step 1: Login
Write-Host "[Step 1/5] Logging in..." -ForegroundColor Yellow
$loginUrl = "$baseUrl/signIn"
$loginData = "username=admin@example.com&password=admin123"

try {
    $session = New-Object Microsoft.PowerShell.Commands.WebRequestSession
    $loginResponse = Invoke-WebRequest -Uri $loginUrl -Method POST -Body $loginData -ContentType "application/x-www-form-urlencoded" -SessionVariable session -UseBasicParsing -MaximumRedirection 0 -ErrorAction SilentlyContinue
    
    # Check if we got redirected (successful login)
    if ($session.Cookies.GetCookies($baseUrl).Count -gt 0) {
        Write-Host "SUCCESS: Logged in successfully" -ForegroundColor Green
    } else {
        Write-Host "WARNING: Login may have failed, continuing anyway..." -ForegroundColor Yellow
    }
} catch {
    if ($_.Exception.Response.StatusCode -eq 302) {
        Write-Host "SUCCESS: Logged in (redirected)" -ForegroundColor Green
    } else {
        Write-Host "ERROR: Login failed - $($_.Exception.Message)" -ForegroundColor Red
        exit 1
    }
}
Write-Host ""

# Step 2: Test TORG-1
Write-Host "[Step 2/5] Testing TORG-1 generation..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg1/1" -Method GET -WebSession $session -UseBasicParsing -TimeoutSec 30
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*") {
        Write-Host "SUCCESS: TORG-1 generated successfully" -ForegroundColor Green
        Write-Host "  - Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  - File Size: $size bytes" -ForegroundColor Gray
        $torg1Success = $true
    } else {
        Write-Host "FAILED: Wrong content type: $contentType" -ForegroundColor Red
        $torg1Success = $false
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    $torg1Success = $false
}
Write-Host ""

# Step 3: Test Nakladnaya
Write-Host "[Step 3/5] Testing Nakladnaya generation..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateNakladnaya/1" -Method GET -WebSession $session -UseBasicParsing -TimeoutSec 30
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*") {
        Write-Host "SUCCESS: Nakladnaya generated successfully" -ForegroundColor Green
        Write-Host "  - Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  - File Size: $size bytes" -ForegroundColor Gray
        $nakladnayaSuccess = $true
    } else {
        Write-Host "FAILED: Wrong content type: $contentType" -ForegroundColor Red
        $nakladnayaSuccess = $false
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    $nakladnayaSuccess = $false
}
Write-Host ""

# Step 4: Test TORG-13
Write-Host "[Step 4/5] Testing TORG-13 generation..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg13/1" -Method GET -WebSession $session -UseBasicParsing -TimeoutSec 30
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*") {
        Write-Host "SUCCESS: TORG-13 generated successfully" -ForegroundColor Green
        Write-Host "  - Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  - File Size: $size bytes" -ForegroundColor Gray
        $torg13Success = $true
    } else {
        Write-Host "FAILED: Wrong content type: $contentType" -ForegroundColor Red
        $torg13Success = $false
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    $torg13Success = $false
}
Write-Host ""

# Step 5: Test TORG-16
Write-Host "[Step 5/5] Testing TORG-16 generation..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg16/1" -Method GET -WebSession $session -UseBasicParsing -TimeoutSec 30
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*") {
        Write-Host "SUCCESS: TORG-16 generated successfully" -ForegroundColor Green
        Write-Host "  - Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  - File Size: $size bytes" -ForegroundColor Gray
        $torg16Success = $true
    } else {
        Write-Host "FAILED: Wrong content type: $contentType" -ForegroundColor Red
        $torg16Success = $false
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    $torg16Success = $false
}
Write-Host ""

# Final Report
Write-Host "============================================" -ForegroundColor Cyan
Write-Host "TEST RESULTS SUMMARY" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

$results = @{
    "TORG-1 (Receipt)" = $torg1Success
    "Nakladnaya (Receipt)" = $nakladnayaSuccess
    "TORG-13 (Transfer)" = $torg13Success
    "TORG-16 (WriteOff)" = $torg16Success
}

$successCount = 0
foreach ($key in $results.Keys) {
    if ($results[$key]) {
        Write-Host "[PASS] $key" -ForegroundColor Green
        $successCount++
    } else {
        Write-Host "[FAIL] $key" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "Total: $successCount / $($results.Count) tests passed" -ForegroundColor $(if ($successCount -eq $results.Count) { "Green" } else { "Yellow" })
Write-Host ""

if ($successCount -eq $results.Count) {
    Write-Host "ALL TESTS PASSED!" -ForegroundColor Green
    exit 0
} else {
    Write-Host "SOME TESTS FAILED!" -ForegroundColor Red
    exit 1
}
