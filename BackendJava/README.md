# FootBase Backend - Java Spring Boot

## 🚀 Hızlı Başlatma

### Windows PowerShell:
```powershell
.\start.ps1
```

### Windows CMD:
```cmd
start.bat
```

### Manuel (Maven yüklüyse):
```bash
mvn spring-boot:run
```

### Manuel (Maven yüklü değilse - Maven Wrapper ile):
```bash
.\mvnw.cmd spring-boot:run
```

## 📋 Gereksinimler

- Java 17 veya üzeri
- PostgreSQL (port 5432)
- Veritabanı: `footbase`
- PostgreSQL kullanıcı: `postgres`
- PostgreSQL şifre: `12345`

## 🔧 Yapılandırma

Veritabanı ayarları `src/main/resources/application.yml` dosyasında:
- URL: `jdbc:postgresql://localhost:5432/footbase`
- Username: `postgres`
- Password: `12345`

## 🌐 API Endpoints

- Ana Sayfa: `http://localhost:8080`
- Health Check: `http://localhost:8080/api/health`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Oyuncular: `http://localhost:8080/api/oyuncular`
- Takımlar: `http://localhost:8080/api/takimlar`
- Maçlar: `http://localhost:8080/api/maclar`

## 🐛 Sorun Giderme

### PostgreSQL bağlantı hatası:
1. PostgreSQL servisinin çalıştığını kontrol et
2. Veritabanını oluştur: `CREATE DATABASE footbase;`
3. Şifrenin doğru olduğundan emin ol

### Port 8080 kullanımda:
- `application.yml`'de `server.port` değerini değiştir

