# Test document generation endpoints
$baseUrl = "http://localhost:8080"

Write-Host "Testing document generation endpoints..." -ForegroundColor Cyan
Write-Host ""

# Test TORG-1
Write-Host "Testing TORG-1 (Receipt ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg1/1" -Method GET -UseBasicParsing -TimeoutSec 10
    if ($response.StatusCode -eq 200) {
        Write-Host "SUCCESS: TORG-1 generated (Size: $($response.RawContentLength) bytes)" -ForegroundColor Green
    }
} catch {
    $statusCode = $_.Exception.Response.StatusCode.value__
    Write-Host "FAILED: HTTP $statusCode - $($_.Exception.Message)" -ForegroundColor Red
}
Write-Host ""

# Test Nakladnaya
Write-Host "Testing Nakladnaya (Receipt ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateNakladnaya/1" -Method GET -UseBasicParsing -TimeoutSec 10
    if ($response.StatusCode -eq 200) {
        Write-Host "SUCCESS: Nakladnaya generated (Size: $($response.RawContentLength) bytes)" -ForegroundColor Green
    }
} catch {
    $statusCode = $_.Exception.Response.StatusCode.value__
    Write-Host "FAILED: HTTP $statusCode - $($_.Exception.Message)" -ForegroundColor Red
}
Write-Host ""

# Test TORG-13
Write-Host "Testing TORG-13 (Transfer ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg13/1" -Method GET -UseBasicParsing -TimeoutSec 10
    if ($response.StatusCode -eq 200) {
        Write-Host "SUCCESS: TORG-13 generated (Size: $($response.RawContentLength) bytes)" -ForegroundColor Green
    }
} catch {
    $statusCode = $_.Exception.Response.StatusCode.value__
    Write-Host "FAILED: HTTP $statusCode - $($_.Exception.Message)" -ForegroundColor Red
}
Write-Host ""

# Test TORG-16
Write-Host "Testing TORG-16 (WriteOff ID=1)..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg16/1" -Method GET -UseBasicParsing -TimeoutSec 10
    if ($response.StatusCode -eq 200) {
        Write-Host "SUCCESS: TORG-16 generated (Size: $($response.RawContentLength) bytes)" -ForegroundColor Green
    }
} catch {
    $statusCode = $_.Exception.Response.StatusCode.value__
    Write-Host "FAILED: HTTP $statusCode - $($_.Exception.Message)" -ForegroundColor Red
}
Write-Host ""

Write-Host "Testing completed!" -ForegroundColor Cyan
