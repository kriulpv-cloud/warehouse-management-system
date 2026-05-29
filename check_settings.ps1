# Check organization settings via web interface
$baseUrl = "http://localhost:8080"

Write-Host "Checking organization settings..." -ForegroundColor Cyan
Write-Host ""

# Login
$loginPage = Invoke-WebRequest -Uri "$baseUrl/signIn" -SessionVariable session -UseBasicParsing
$loginData = @{
    email = "admin@example.com"
    password = "admin123"
}
$loginResponse = Invoke-WebRequest -Uri "$baseUrl/signIn" -Method POST -Body $loginData -WebSession $session -UseBasicParsing -MaximumRedirection 5

# Get settings page
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/settings" -WebSession $session -UseBasicParsing
    
    # Extract organization name
    if ($response.Content -match 'id="organizationName"[^>]*value="([^"]*)"') {
        $orgName = $matches[1]
        Write-Host "Organization Name: $orgName" -ForegroundColor Green
    }
    
    # Extract OGRN
    if ($response.Content -match 'id="ogrn"[^>]*value="([^"]*)"') {
        $ogrn = $matches[1]
        Write-Host "OGRN: $ogrn" -ForegroundColor Green
    }
    
    # Extract address
    if ($response.Content -match 'id="address"[^>]*>([^<]*)') {
        $address = $matches[1]
        Write-Host "Address: $address" -ForegroundColor Green
    }
    
    Write-Host ""
    Write-Host "Settings page loaded successfully!" -ForegroundColor Green
    
} catch {
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
}
