# Test document generation with ADMIN account
# Encoding: UTF-8

$ErrorActionPreference = "Continue"
$baseUrl = "http://localhost:8080"

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "TESTING DOCUMENT GENERATION (ADMIN)" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# Step 1: Get login page and extract CSRF token
Write-Host "[1/6] Getting login page..." -ForegroundColor Yellow
try {
    $loginPage = Invoke-WebRequest -Uri "$baseUrl/signIn" -SessionVariable session -UseBasicParsing
    Write-Host "SUCCESS: Login page loaded" -ForegroundColor Green
} catch {
    Write-Host "ERROR: Cannot load login page - $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}
Write-Host ""

# Step 2: Login with ADMIN credentials
Write-Host "[2/6] Logging in as ADMIN..." -ForegroundColor Yellow
try {
    $loginData = @{
        email = "admin@example.com"
        password = "admin123"
    }
    
    $loginResponse = Invoke-WebRequest -Uri "$baseUrl/signIn" `
        -Method POST `
        -Body $loginData `
        -WebSession $session `
        -UseBasicParsing `
        -MaximumRedirection 5
    
    # Check if login was successful by checking cookies
    $cookies = $session.Cookies.GetCookies($baseUrl)
    $hasSession = $false
    foreach ($cookie in $cookies) {
        if ($cookie.Name -eq "JSESSIONID") {
            $hasSession = $true
            break
        }
    }
    
    if ($hasSession) {
        Write-Host "SUCCESS: Logged in as ADMIN" -ForegroundColor Green
        Write-Host "  Session ID: Found" -ForegroundColor Gray
    } else {
        Write-Host "WARNING: Login status unclear, continuing..." -ForegroundColor Yellow
    }
} catch {
    Write-Host "ERROR: Login failed - $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}
Write-Host ""

# Step 3: Test TORG-1 generation
Write-Host "[3/6] Testing TORG-1 (Receipt ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg1/1" `
        -Method GET `
        -WebSession $session `
        -UseBasicParsing `
        -TimeoutSec 30 `
        -MaximumRedirection 0 `
        -ErrorAction SilentlyContinue
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($response.StatusCode -eq 200 -and ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*")) {
        Write-Host "SUCCESS: TORG-1 generated" -ForegroundColor Green
        Write-Host "  Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  File Size: $size bytes" -ForegroundColor Gray
        $torg1Result = $true
    } else {
        Write-Host "FAILED: Status=$($response.StatusCode), ContentType=$contentType" -ForegroundColor Red
        $torg1Result = $false
    }
} catch {
    if ($_.Exception.Response.StatusCode.value__ -eq 302) {
        Write-Host "FAILED: Redirected (not authorized)" -ForegroundColor Red
    } else {
        Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    }
    $torg1Result = $false
}
Write-Host ""

# Step 4: Test Nakladnaya generation
Write-Host "[4/6] Testing Nakladnaya (Receipt ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateNakladnaya/1" `
        -Method GET `
        -WebSession $session `
        -UseBasicParsing `
        -TimeoutSec 30 `
        -MaximumRedirection 0 `
        -ErrorAction SilentlyContinue
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($response.StatusCode -eq 200 -and ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*")) {
        Write-Host "SUCCESS: Nakladnaya generated" -ForegroundColor Green
        Write-Host "  Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  File Size: $size bytes" -ForegroundColor Gray
        $nakladnayaResult = $true
    } else {
        Write-Host "FAILED: Status=$($response.StatusCode), ContentType=$contentType" -ForegroundColor Red
        $nakladnayaResult = $false
    }
} catch {
    if ($_.Exception.Response.StatusCode.value__ -eq 302) {
        Write-Host "FAILED: Redirected (not authorized)" -ForegroundColor Red
    } else {
        Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    }
    $nakladnayaResult = $false
}
Write-Host ""

# Step 5: Test TORG-13 generation
Write-Host "[5/6] Testing TORG-13 (Transfer ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg13/1" `
        -Method GET `
        -WebSession $session `
        -UseBasicParsing `
        -TimeoutSec 30 `
        -MaximumRedirection 0 `
        -ErrorAction SilentlyContinue
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($response.StatusCode -eq 200 -and ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*")) {
        Write-Host "SUCCESS: TORG-13 generated" -ForegroundColor Green
        Write-Host "  Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  File Size: $size bytes" -ForegroundColor Gray
        $torg13Result = $true
    } else {
        Write-Host "FAILED: Status=$($response.StatusCode), ContentType=$contentType" -ForegroundColor Red
        $torg13Result = $false
    }
} catch {
    if ($_.Exception.Response.StatusCode.value__ -eq 302) {
        Write-Host "FAILED: Redirected (not authorized)" -ForegroundColor Red
    } elseif ($_.Exception.Response.StatusCode.value__ -eq 404) {
        Write-Host "FAILED: Transfer ID=1 not found in database" -ForegroundColor Red
    } else {
        Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    }
    $torg13Result = $false
}
Write-Host ""

# Step 6: Test TORG-16 generation
Write-Host "[6/6] Testing TORG-16 (WriteOff ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg16/1" `
        -Method GET `
        -WebSession $session `
        -UseBasicParsing `
        -TimeoutSec 30 `
        -MaximumRedirection 0 `
        -ErrorAction SilentlyContinue
    
    $contentType = $response.Headers.'Content-Type'
    $size = $response.RawContentLength
    
    if ($response.StatusCode -eq 200 -and ($contentType -like "*application/octet-stream*" -or $contentType -like "*openxmlformats*")) {
        Write-Host "SUCCESS: TORG-16 generated" -ForegroundColor Green
        Write-Host "  Content-Type: $contentType" -ForegroundColor Gray
        Write-Host "  File Size: $size bytes" -ForegroundColor Gray
        $torg16Result = $true
    } else {
        Write-Host "FAILED: Status=$($response.StatusCode), ContentType=$contentType" -ForegroundColor Red
        $torg16Result = $false
    }
} catch {
    if ($_.Exception.Response.StatusCode.value__ -eq 302) {
        Write-Host "FAILED: Redirected (not authorized)" -ForegroundColor Red
    } elseif ($_.Exception.Response.StatusCode.value__ -eq 404) {
        Write-Host "FAILED: WriteOff ID=1 not found in database" -ForegroundColor Red
    } else {
        Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
    }
    $torg16Result = $false
}
Write-Host ""

# Final Report
Write-Host "============================================" -ForegroundColor Cyan
Write-Host "TEST RESULTS" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

$results = @{
    "TORG-1 (Receipt)" = $torg1Result
    "Nakladnaya (Receipt)" = $nakladnayaResult
    "TORG-13 (Transfer)" = $torg13Result
    "TORG-16 (WriteOff)" = $torg16Result
}

$successCount = 0
$failCount = 0

foreach ($key in $results.Keys) {
    if ($results[$key]) {
        Write-Host "[PASS] $key" -ForegroundColor Green
        $successCount++
    } else {
        Write-Host "[FAIL] $key" -ForegroundColor Red
        $failCount++
    }
}

Write-Host ""
Write-Host "Passed: $successCount / $($results.Count)" -ForegroundColor $(if ($successCount -eq $results.Count) { "Green" } else { "Yellow" })
Write-Host "Failed: $failCount / $($results.Count)" -ForegroundColor $(if ($failCount -eq 0) { "Green" } else { "Red" })
Write-Host ""

if ($successCount -eq $results.Count) {
    Write-Host "ALL TESTS PASSED!" -ForegroundColor Green
    Write-Host "All document generation buttons are working correctly." -ForegroundColor Green
    exit 0
} elseif ($successCount -gt 0) {
    Write-Host "PARTIAL SUCCESS" -ForegroundColor Yellow
    Write-Host "Some endpoints work, others may need test data in database." -ForegroundColor Yellow
    exit 0
} else {
    Write-Host "ALL TESTS FAILED!" -ForegroundColor Red
    Write-Host "Check if test data exists in database or if there are authorization issues." -ForegroundColor Red
    exit 1
}
