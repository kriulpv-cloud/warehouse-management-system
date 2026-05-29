# Test document generation for Receipt ID=9
$baseUrl = "http://localhost:8080"

Write-Host "Testing document generation for Receipt ID=9..." -ForegroundColor Cyan
Write-Host ""

# Login
Write-Host "Logging in..." -ForegroundColor Yellow
$loginPage = Invoke-WebRequest -Uri "$baseUrl/signIn" -SessionVariable session -UseBasicParsing
$loginData = @{
    email = "admin@example.com"
    password = "admin123"
}
$loginResponse = Invoke-WebRequest -Uri "$baseUrl/signIn" -Method POST -Body $loginData -WebSession $session -UseBasicParsing -MaximumRedirection 5
Write-Host "Logged in" -ForegroundColor Green
Write-Host ""

# Test TORG-1
Write-Host "Testing TORG-1 for Receipt ID=9..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg1/9" -WebSession $session -UseBasicParsing -TimeoutSec 30
    Write-Host "SUCCESS: File size = $($response.RawContentLength) bytes" -ForegroundColor Green
    Write-Host "Content-Type: $($response.Headers.'Content-Type')" -ForegroundColor Gray
} catch {
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $statusCode = $_.Exception.Response.StatusCode.value__
        Write-Host "Status Code: $statusCode" -ForegroundColor Red
    }
}
Write-Host ""

# Test Nakladnaya
Write-Host "Testing Nakladnaya for Receipt ID=9..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/generateNakladnaya/9" -WebSession $session -UseBasicParsing -TimeoutSec 30
    Write-Host "SUCCESS: File size = $($response.RawContentLength) bytes" -ForegroundColor Green
    Write-Host "Content-Type: $($response.Headers.'Content-Type')" -ForegroundColor Gray
} catch {
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $statusCode = $_.Exception.Response.StatusCode.value__
        Write-Host "Status Code: $statusCode" -ForegroundColor Red
    }
}
