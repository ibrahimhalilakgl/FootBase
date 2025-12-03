Write-Host "========================================" -ForegroundColor Cyan
Write-Host "FootBase Backend Baslatiliyor..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Set-Location $PSScriptRoot

Write-Host "PostgreSQL baglantisi kontrol ediliyor..." -ForegroundColor Yellow
Start-Sleep -Seconds 2

Write-Host ""
Write-Host "Backend baslatiliyor (ilk seferde bagimliliklari indirecek, lutfen bekleyin)..." -ForegroundColor Green
Write-Host ""

& .\mvnw.cmd spring-boot:run

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "HATA: Backend baslatilamadi!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Kontrol et:" -ForegroundColor Yellow
    Write-Host "1. PostgreSQL calisiyor mu? (port 5432)"
    Write-Host "2. Veritabani 'footbase' olusturuldu mu?"
    Write-Host "3. PostgreSQL sifresi '12345' mi?"
    Write-Host ""
    Read-Host "Devam etmek icin Enter'a basin"
}

