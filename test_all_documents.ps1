# Test all documents download
$baseUrl = "http://localhost:8080"

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "TESTING ALL DOCUMENTS DOWNLOAD" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# Login
Write-Host "[1/3] Logging in..." -ForegroundColor Yellow
$loginPage = Invoke-WebRequest -Uri "$baseUrl/signIn" -SessionVariable session -UseBasicParsing
$loginData = @{
    email = "admin@example.com"
    password = "admin123"
}
$loginResponse = Invoke-WebRequest -Uri "$baseUrl/signIn" -Method POST -Body $loginData -WebSession $session -UseBasicParsing -MaximumRedirection 5
Write-Host "SUCCESS: Logged in" -ForegroundColor Green
Write-Host ""

# Get documents list
Write-Host "[2/3] Getting documents list..." -ForegroundColor Yellow
try {
    $documentsPage = Invoke-WebRequest -Uri "$baseUrl/documents" -WebSession $session -UseBasicParsing
    
    # Extract all document IDs
    $documentIds = [regex]::Matches($documentsPage.Content, 'download/(\d+)') | ForEach-Object { $_.Groups[1].Value } | Select-Object -Unique
    
    Write-Host "Found $($documentIds.Count) documents" -ForegroundColor Green
    Write-Host ""
    
    # Test each document
    Write-Host "[3/3] Testing downloads..." -ForegroundColor Yellow
    Write-Host ""
    
    $successCount = 0
    $failCount = 0
    
    foreach ($docId in $documentIds) {
        Write-Host "Document ID=$docId..." -ForegroundColor Gray -NoNewline
        
        try {
            $response = Invoke-WebRequest -Uri "$baseUrl/download/$docId" -WebSession $session -UseBasicParsing -TimeoutSec 10
            
            if ($response.StatusCode -eq 200) {
                $size = $response.RawContentLength
                Write-Host " SUCCESS ($size bytes)" -ForegroundColor Green
                $successCount++
            } else {
                Write-Host " FAILED (HTTP $($response.StatusCode))" -ForegroundColor Red
                $failCount++
            }
        } catch {
            $statusCode = $_.Exception.Response.StatusCode.value__
            if ($statusCode) {
                Write-Host " FAILED (HTTP $statusCode)" -ForegroundColor Red
            } else {
                Write-Host " FAILED ($($_.Exception.Message))" -ForegroundColor Red
            }
            $failCount++
        }
    }
    
    Write-Host ""
    Write-Host "============================================" -ForegroundColor Cyan
    Write-Host "RESULTS" -ForegroundColor Cyan
    Write-Host "============================================" -ForegroundColor Cyan
    Write-Host "Success: $successCount" -ForegroundColor Green
    Write-Host "Failed: $failCount" -ForegroundColor Red
    Write-Host ""
    
    if ($failCount -eq 0) {
        Write-Host "ALL DOCUMENTS CAN BE DOWNLOADED!" -ForegroundColor Green
    } else {
        Write-Host "SOME DOCUMENTS FAILED!" -ForegroundColor Yellow
    }
    
} catch {
    Write-Host "ERROR: Cannot access documents page" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
}
