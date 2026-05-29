# Скрипт автоматического тестирования генерации документов
# Кодировка: UTF-8

$ErrorActionPreference = "Continue"
$baseUrl = "http://localhost:8080"
$loginUrl = "$baseUrl/signIn"

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "АВТОМАТИЧЕСКОЕ ТЕСТИРОВАНИЕ ГЕНЕРАЦИИ ДОКУМЕНТОВ" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Функция для логина и получения сессии
function Get-AuthenticatedSession {
    Write-Host "[1/6] Авторизация в системе..." -ForegroundColor Yellow
    
    $loginData = @{
        username = "admin@example.com"
        password = "admin123"
    }
    
    try {
        $session = New-Object Microsoft.PowerShell.Commands.WebRequestSession
        $response = Invoke-WebRequest -Uri $loginUrl -Method POST -Body $loginData -SessionVariable session -UseBasicParsing
        Write-Host "✓ Авторизация успешна" -ForegroundColor Green
        return $session
    } catch {
        Write-Host "✗ Ошибка авторизации: $_" -ForegroundColor Red
        return $null
    }
}

# Функция для создания тестовой приемки
function Create-TestReceipt {
    param($session)
    
    Write-Host "[2/6] Создание тестовой приемки..." -ForegroundColor Yellow
    
    $receiptData = @{
        supplier = "Тестовый поставщик"
        stockId = 1
        items = @(
            @{ itemId = 1; quantity = 10 }
        )
    }
    
    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/newReceipt" -Method POST -Body $receiptData -WebSession $session -UseBasicParsing
        Write-Host "✓ Тестовая приемка создана" -ForegroundColor Green
        return $true
    } catch {
        Write-Host "⚠ Приемка уже существует или ошибка создания" -ForegroundColor Yellow
        return $true  # Продолжаем тестирование с существующими данными
    }
}

# Функция для тестирования генерации документа
function Test-DocumentGeneration {
    param(
        [string]$endpoint,
        [string]$documentName,
        [int]$id,
        $session
    )
    
    $url = "$baseUrl$endpoint/$id"
    
    try {
        Write-Host "  Тестирование: $url" -ForegroundColor Gray
        $response = Invoke-WebRequest -Uri $url -Method GET -WebSession $session -UseBasicParsing -TimeoutSec 30
        
        if ($response.StatusCode -eq 200) {
            $contentType = $response.Headers.'Content-Type'
            $contentDisposition = $response.Headers.'Content-Disposition'
            
            if ($contentType -like "*application/octet-stream*" -or $contentType -like "*application/vnd.openxmlformats*") {
                Write-Host "  ✓ $documentName - УСПЕШНО (Размер: $($response.RawContentLength) байт)" -ForegroundColor Green
                return $true
            } else {
                Write-Host "  ✗ $documentName - ОШИБКА: Неверный тип контента ($contentType)" -ForegroundColor Red
                return $false
            }
        } else {
            Write-Host "  ✗ $documentName - ОШИБКА: HTTP $($response.StatusCode)" -ForegroundColor Red
            return $false
        }
    } catch {
        $statusCode = $_.Exception.Response.StatusCode.value__
        if ($statusCode -eq 404) {
            Write-Host "  ✗ $documentName - ОШИБКА 404: Запись с ID=$id не найдена" -ForegroundColor Red
        } elseif ($statusCode -eq 403) {
            Write-Host "  ✗ $documentName - ОШИБКА 403: Доступ запрещен" -ForegroundColor Red
        } elseif ($statusCode -eq 500) {
            Write-Host "  ✗ $documentName - ОШИБКА 500: Внутренняя ошибка сервера" -ForegroundColor Red
        } else {
            Write-Host "  ✗ $documentName - ОШИБКА: $_" -ForegroundColor Red
        }
        return $false
    }
}

# Основной процесс тестирования
Write-Host "Начало тестирования..." -ForegroundColor Cyan
Write-Host ""

# Шаг 1: Авторизация
$session = Get-AuthenticatedSession
if ($null -eq $session) {
    Write-Host ""
    Write-Host "ТЕСТИРОВАНИЕ ПРЕРВАНО: Не удалось авторизоваться" -ForegroundColor Red
    exit 1
}

Write-Host ""

# Шаг 2: Создание тестовых данных (опционально)
Create-TestReceipt -session $session
Write-Host ""

# Шаг 3: Тестирование генерации ТОРГ-1
Write-Host "[3/6] Тестирование генерации ТОРГ-1..." -ForegroundColor Yellow
$torg1Result = Test-DocumentGeneration -endpoint "/generateTorg1" -documentName "ТОРГ-1" -id 1 -session $session
Write-Host ""

# Шаг 4: Тестирование генерации Накладной
Write-Host "[4/6] Тестирование генерации Накладной..." -ForegroundColor Yellow
$nakladnayaResult = Test-DocumentGeneration -endpoint "/generateNakladnaya" -documentName "Накладная" -id 1 -session $session
Write-Host ""

# Шаг 5: Тестирование генерации ТОРГ-13
Write-Host "[5/6] Тестирование генерации ТОРГ-13..." -ForegroundColor Yellow
$torg13Result = Test-DocumentGeneration -endpoint "/generateTorg13" -documentName "ТОРГ-13" -id 1 -session $session
Write-Host ""

# Шаг 6: Тестирование генерации ТОРГ-16
Write-Host "[6/6] Тестирование генерации ТОРГ-16..." -ForegroundColor Yellow
$torg16Result = Test-DocumentGeneration -endpoint "/generateTorg16" -documentName "ТОРГ-16" -id 1 -session $session
Write-Host ""

# Итоговый отчет
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "ИТОГОВЫЙ ОТЧЕТ" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$results = @{
    "ТОРГ-1 (Приемка)" = $torg1Result
    "Накладная (Приемка)" = $nakladnayaResult
    "ТОРГ-13 (Перемещение)" = $torg13Result
    "ТОРГ-16 (Списание)" = $torg16Result
}

$successCount = 0
$failCount = 0

foreach ($key in $results.Keys) {
    if ($results[$key]) {
        Write-Host "✓ $key - РАБОТАЕТ" -ForegroundColor Green
        $successCount++
    } else {
        Write-Host "✗ $key - НЕ РАБОТАЕТ" -ForegroundColor Red
        $failCount++
    }
}

Write-Host ""
Write-Host "Успешно: $successCount из $($results.Count)" -ForegroundColor $(if ($successCount -eq $results.Count) { "Green" } else { "Yellow" })
Write-Host "Ошибок: $failCount из $($results.Count)" -ForegroundColor $(if ($failCount -eq 0) { "Green" } else { "Red" })
Write-Host ""

if ($successCount -eq $results.Count) {
    Write-Host "✓ ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО!" -ForegroundColor Green
    exit 0
} else {
    Write-Host "⚠ НЕКОТОРЫЕ ТЕСТЫ НЕ ПРОШЛИ" -ForegroundColor Yellow
    exit 1
}
