@echo off
echo ========================================
echo FootBase Backend Baslatiliyor...
echo ========================================
echo.

cd /d "%~dp0"

echo PostgreSQL baglantisi kontrol ediliyor...
timeout /t 2 /nobreak >nul

echo.
echo Backend baslatiliyor (ilk seferde bagimliliklari indirecek, lutfen bekleyin)...
echo.

call mvnw.cmd spring-boot:run

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo HATA: Backend baslatilamadi!
    echo.
    echo Kontrol et:
    echo 1. PostgreSQL calisiyor mu? (port 5432)
    echo 2. Veritabani 'footbase' olusturuldu mu?
    echo 3. PostgreSQL sifresi '12345' mi?
    echo.
    pause
)

