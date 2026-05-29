# Test document download from documents section
$baseUrl = "http://localhost:8080"

Write-Host "Testing document download..." -ForegroundColor Cyan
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

# Get documents list
Write-Host "Getting documents list..." -ForegroundColor Yellow
try {
    $documentsPage = Invoke-WebRequest -Uri "$baseUrl/documents" -WebSession $session -UseBasicParsing
    
    # Extract document IDs from the page
    if ($documentsPage.Content -match 'download/(\d+)') {
        $documentId = $matches[1]
        Write-Host "Found document ID: $documentId" -ForegroundColor Green
        Write-Host ""
        
        # Try to download
        Write-Host "Testing download for document ID=$documentId..." -ForegroundColor Yellow
        try {
            $response = Invoke-WebRequest -Uri "$baseUrl/download/$documentId" -WebSession $session -UseBasicParsing -TimeoutSec 30
            
            if ($response.StatusCode -eq 200) {
                Write-Host "SUCCESS: Document downloaded" -ForegroundColor Green
                Write-Host "  File size: $($response.RawContentLength) bytes" -ForegroundColor Gray
                Write-Host "  Content-Type: $($response.Headers.'Content-Type')" -ForegroundColor Gray
                
                $disposition = $response.Headers.'Content-Disposition'
                if ($disposition -match 'filename=(.+)') {
                    Write-Host "  Filename: $($matches[1])" -ForegroundColor Gray
                }
            } else {
                Write-Host "FAILED: Status code $($response.StatusCode)" -ForegroundColor Red
            }
        } catch {
            Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
        }
    } else {
        Write-Host "No documents found in the list" -ForegroundColor Yellow
    }
} catch {
    Write-Host "ERROR: Cannot access documents page" -ForegroundColor Red
}
