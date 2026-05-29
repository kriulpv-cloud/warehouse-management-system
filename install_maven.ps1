# Скрипт установки Maven
$ErrorActionPreference = "Stop"

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Установка Apache Maven" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

$mavenVersion = "3.9.9"
$mavenUrl = "https://archive.apache.org/dist/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"
$installPath = "C:\Program Files\Apache\Maven"
$tempZip = "$env:TEMP\maven.zip"

try {
    # Создаем директорию
    Write-Host "Создание директории $installPath..." -ForegroundColor Yellow
    New-Item -ItemType Directory -Path $installPath -Force | Out-Null
    
    # Скачиваем Maven
    Write-Host "Скачивание Maven $mavenVersion..." -ForegroundColor Yellow
    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
    Invoke-WebRequest -Uri $mavenUrl -OutFile $tempZip -UseBasicParsing
    
    # Распаковываем
    Write-Host "Распаковка Maven..." -ForegroundColor Yellow
    Expand-Archive -Path $tempZip -DestinationPath $installPath -Force
    
    # Перемещаем файлы на уровень выше
    $extractedFolder = Get-ChildItem -Path $installPath -Filter "apache-maven-*" -Directory | Select-Object -First 1
    if ($extractedFolder) {
        Get-ChildItem -Path $extractedFolder.FullName | Move-Item -Destination $installPath -Force
        Remove-Item -Path $extractedFolder.FullName -Recurse -Force
    }
    
    # Добавляем в PATH
    Write-Host "Добавление Maven в PATH..." -ForegroundColor Yellow
    $mavenBin = "$installPath\bin"
    $currentPath = [Environment]::GetEnvironmentVariable("Path", "Machine")
    
    if ($currentPath -notlike "*$mavenBin*") {
        $newPath = "$currentPath;$mavenBin"
        [Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")
        $env:Path = "$env:Path;$mavenBin"
    }
    
    # Очистка
    Remove-Item -Path $tempZip -Force -ErrorAction SilentlyContinue
    
    Write-Host "========================================" -ForegroundColor Green
    Write-Host "Maven успешно установлен!" -ForegroundColor Green
    Write-Host "Путь: $installPath" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Green
    
    # Проверка
    & "$mavenBin\mvn.cmd" --version
    
} catch {
    Write-Host "ОШИБКА: $_" -ForegroundColor Red
    exit 1
}
