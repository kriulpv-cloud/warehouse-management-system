# Create test data for document generation testing
$baseUrl = "http://localhost:8080"

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "CREATING TEST DATA" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# Step 1: Login
Write-Host "[1/4] Logging in as ADMIN..." -ForegroundColor Yellow
try {
    $loginPage = Invoke-WebRequest -Uri "$baseUrl/signIn" -SessionVariable session -UseBasicParsing
    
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
    
    Write-Host "SUCCESS: Logged in" -ForegroundColor Green
} catch {
    Write-Host "ERROR: Login failed" -ForegroundColor Red
    exit 1
}
Write-Host ""

# Step 2: Check existing receipts
Write-Host "[2/4] Checking existing data..." -ForegroundColor Yellow
try {
    $receiptsPage = Invoke-WebRequest -Uri "$baseUrl/receipts" -WebSession $session -UseBasicParsing
    
    if ($receiptsPage.Content -match 'receipt\.id}">(\d+)</a>') {
        $receiptId = $matches[1]
        Write-Host "Found existing Receipt ID: $receiptId" -ForegroundColor Green
    } else {
        Write-Host "No receipts found in database" -ForegroundColor Yellow
        $receiptId = $null
    }
} catch {
    Write-Host "ERROR: Cannot check receipts" -ForegroundColor Red
    $receiptId = $null
}

try {
    $transfersPage = Invoke-WebRequest -Uri "$baseUrl/transfers" -WebSession $session -UseBasicParsing
    
    if ($transfersPage.Content -match 'transfer\.id}">(\d+)</a>') {
        $transferId = $matches[1]
        Write-Host "Found existing Transfer ID: $transferId" -ForegroundColor Green
    } else {
        Write-Host "No transfers found in database" -ForegroundColor Yellow
        $transferId = $null
    }
} catch {
    Write-Host "ERROR: Cannot check transfers" -ForegroundColor Red
    $transferId = $null
}

try {
    $writeOffsPage = Invoke-WebRequest -Uri "$baseUrl/writeOffs" -WebSession $session -UseBasicParsing
    
    if ($writeOffsPage.Content -match 'writeOff\.id}">(\d+)</a>') {
        $writeOffId = $matches[1]
        Write-Host "Found existing WriteOff ID: $writeOffId" -ForegroundColor Green
    } else {
        Write-Host "No write-offs found in database" -ForegroundColor Yellow
        $writeOffId = $null
    }
} catch {
    Write-Host "ERROR: Cannot check write-offs" -ForegroundColor Red
    $writeOffId = $null
}
Write-Host ""

# Step 3: Test with found IDs
Write-Host "[3/4] Testing document generation with existing data..." -ForegroundColor Yellow
Write-Host ""

$testResults = @{}

if ($receiptId) {
    Write-Host "Testing TORG-1 with Receipt ID=$receiptId..." -ForegroundColor Gray
    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg1/$receiptId" `
            -WebSession $session `
            -UseBasicParsing `
            -TimeoutSec 30 `
            -MaximumRedirection 0 `
            -ErrorAction SilentlyContinue
        
        if ($response.StatusCode -eq 200) {
            Write-Host "  SUCCESS: TORG-1 generated ($($response.RawContentLength) bytes)" -ForegroundColor Green
            $testResults["TORG-1"] = $true
        }
    } catch {
        Write-Host "  FAILED: $($_.Exception.Message)" -ForegroundColor Red
        $testResults["TORG-1"] = $false
    }
    
    Write-Host "Testing Nakladnaya with Receipt ID=$receiptId..." -ForegroundColor Gray
    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/generateNakladnaya/$receiptId" `
            -WebSession $session `
            -UseBasicParsing `
            -TimeoutSec 30 `
            -MaximumRedirection 0 `
            -ErrorAction SilentlyContinue
        
        if ($response.StatusCode -eq 200) {
            Write-Host "  SUCCESS: Nakladnaya generated ($($response.RawContentLength) bytes)" -ForegroundColor Green
            $testResults["Nakladnaya"] = $true
        }
    } catch {
        Write-Host "  FAILED: $($_.Exception.Message)" -ForegroundColor Red
        $testResults["Nakladnaya"] = $false
    }
} else {
    Write-Host "Skipping Receipt tests (no data)" -ForegroundColor Yellow
    $testResults["TORG-1"] = $null
    $testResults["Nakladnaya"] = $null
}

if ($transferId) {
    Write-Host "Testing TORG-13 with Transfer ID=$transferId..." -ForegroundColor Gray
    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg13/$transferId" `
            -WebSession $session `
            -UseBasicParsing `
            -TimeoutSec 30 `
            -MaximumRedirection 0 `
            -ErrorAction SilentlyContinue
        
        if ($response.StatusCode -eq 200) {
            Write-Host "  SUCCESS: TORG-13 generated ($($response.RawContentLength) bytes)" -ForegroundColor Green
            $testResults["TORG-13"] = $true
        }
    } catch {
        Write-Host "  FAILED: $($_.Exception.Message)" -ForegroundColor Red
        $testResults["TORG-13"] = $false
    }
} else {
    Write-Host "Skipping Transfer tests (no data)" -ForegroundColor Yellow
    $testResults["TORG-13"] = $null
}

if ($writeOffId) {
    Write-Host "Testing TORG-16 with WriteOff ID=$writeOffId..." -ForegroundColor Gray
    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/generateTorg16/$writeOffId" `
            -WebSession $session `
            -UseBasicParsing `
            -TimeoutSec 30 `
            -MaximumRedirection 0 `
            -ErrorAction SilentlyContinue
        
        if ($response.StatusCode -eq 200) {
            Write-Host "  SUCCESS: TORG-16 generated ($($response.RawContentLength) bytes)" -ForegroundColor Green
            $testResults["TORG-16"] = $true
        }
    } catch {
        Write-Host "  FAILED: $($_.Exception.Message)" -ForegroundColor Red
        $testResults["TORG-16"] = $false
    }
} else {
    Write-Host "Skipping WriteOff tests (no data)" -ForegroundColor Yellow
    $testResults["TORG-16"] = $null
}
Write-Host ""

# Step 4: Final Report
Write-Host "[4/4] FINAL REPORT" -ForegroundColor Yellow
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

$passCount = 0
$failCount = 0
$skipCount = 0

foreach ($key in $testResults.Keys) {
    if ($testResults[$key] -eq $true) {
        Write-Host "[PASS] $key" -ForegroundColor Green
        $passCount++
    } elseif ($testResults[$key] -eq $false) {
        Write-Host "[FAIL] $key" -ForegroundColor Red
        $failCount++
    } else {
        Write-Host "[SKIP] $key (no test data)" -ForegroundColor Yellow
        $skipCount++
    }
}

Write-Host ""
Write-Host "Passed: $passCount" -ForegroundColor Green
Write-Host "Failed: $failCount" -ForegroundColor Red
Write-Host "Skipped: $skipCount (no data in database)" -ForegroundColor Yellow
Write-Host ""

if ($passCount -gt 0 -and $failCount -eq 0) {
    Write-Host "SUCCESS: All available endpoints are working!" -ForegroundColor Green
    Write-Host ""
    Write-Host "To test skipped endpoints, create data through the web interface:" -ForegroundColor Cyan
    Write-Host "  - Receipts: $baseUrl/newReceipt" -ForegroundColor Gray
    Write-Host "  - Transfers: $baseUrl/newTransfer" -ForegroundColor Gray
    Write-Host "  - WriteOffs: $baseUrl/newWriteOff" -ForegroundColor Gray
    exit 0
} elseif ($passCount -gt 0) {
    Write-Host "PARTIAL: Some endpoints work, some failed" -ForegroundColor Yellow
    exit 1
} else {
    Write-Host "FAILED: No endpoints could be tested successfully" -ForegroundColor Red
    exit 1
}
