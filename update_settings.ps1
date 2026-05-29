# Update organization settings via web interface
$baseUrl = "http://localhost:8080"

Write-Host "Updating organization settings..." -ForegroundColor Cyan

# Login
$loginPage = Invoke-WebRequest -Uri "$baseUrl/signIn" -SessionVariable session -UseBasicParsing
$loginData = @{
    email = "admin@example.com"
    password = "admin123"
}
$loginResponse = Invoke-WebRequest -Uri "$baseUrl/signIn" -Method POST -Body $loginData -WebSession $session -UseBasicParsing -MaximumRedirection 5

# Update settings
$settingsData = @{
    organizationType = "IP"
    organizationName = "ИП Чернов Игорь Александрович"
    inn = "231114500026"
    ogrn = "306231114500026"
    address = "Краснодар, Краснодарский край, ул. Тюляева, 16/1, 350080"
    phone = ""
    email = ""
    directorName = "Чернов Игорь Александрович"
    accountantName = ""
    bankName = ""
    bik = ""
    checkingAccount = ""
    correspondentAccount = ""
}

try {
    $response = Invoke-WebRequest -Uri "$baseUrl/settings" -Method POST -Body $settingsData -WebSession $session -UseBasicParsing -MaximumRedirection 5
    Write-Host "SUCCESS: Settings updated!" -ForegroundColor Green
} catch {
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
}
