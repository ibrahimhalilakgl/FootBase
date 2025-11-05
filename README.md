# FootBase - Futbol Veritabanı

FootBase, IMDB'nin futbol versiyonu olarak tasarlanmış modern bir web uygulamasıdır. Futbol oyuncuları ve takımları hakkında kapsamlı bilgiler sunar.

## 🚀 Özellikler

- **Oyuncu Veritabanı**: Binlerce futbol oyuncusunun detaylı bilgileri
- **Takım Bilgileri**: Kulüp tarihi, kadro ve başarılar
- **Arama ve Filtreleme**: Gelişmiş arama ve filtreleme seçenekleri
- **Değerlendirme Sistemi**: Oyuncu ve takım değerlendirmeleri
- **Responsive Tasarım**: Mobil ve masaüstü uyumlu
- **Modern UI**: Kullanıcı dostu arayüz

## 🛠️ Teknolojiler

- **React 18** - Modern React hooks ve functional components
- **TypeScript** - Tip güvenliği
- **React Router** - Sayfa yönlendirme
- **Lucide React** - Modern ikonlar
- **CSS3** - Responsive tasarım
- **HTML5** - Semantic markup

## 📦 Kurulum

1. Projeyi klonlayın:
```bash
git clone <repository-url>
cd footbase
```

2. Bağımlılıkları yükleyin:
```bash
npm install
```

3. Geliştirme sunucusunu başlatın:
```bash
npm start
```

4. Tarayıcınızda `http://localhost:3000` adresini açın.

## 🏗️ Proje Yapısı

```
src/
├── components/          # Yeniden kullanılabilir bileşenler
│   ├── Header.tsx
│   └── Header.css
├── pages/              # Sayfa bileşenleri
│   ├── Home.tsx
│   ├── Players.tsx
│   ├── Teams.tsx
│   ├── PlayerDetail.tsx
│   ├── TeamDetail.tsx
│   └── *.css
├── App.tsx             # Ana uygulama bileşeni
├── App.css
├── index.tsx           # Uygulama giriş noktası
└── index.css           # Global stiller
```

## 🎯 Sayfalar

- **Ana Sayfa**: Öne çıkan oyuncular ve genel istatistikler
- **Oyuncular**: Tüm oyuncuları listeleme ve arama
- **Takımlar**: Futbol kulüplerini görüntüleme
- **Oyuncu Detayı**: Bireysel oyuncu profilleri
- **Takım Detayı**: Kulüp bilgileri ve kadro

## 🔍 Arama ve Filtreleme

- Oyuncu adı, takım, ülke bazında arama
- Pozisyon ve lig bazında filtreleme
- Gerçek zamanlı arama sonuçları

## ⭐ Değerlendirme Sistemi

- 5 yıldızlı değerlendirme sistemi
- Kullanıcı yorumları
- İstatistiksel değerlendirme dağılımı

## 📱 Responsive Tasarım

- Mobil öncelikli tasarım
- Tablet ve masaüstü uyumlu
- Esnek grid sistemi

## 🚀 Geliştirme

### Geliştirme Sunucusu
```bash
npm start
```

### Build
```bash
npm run build
```

### Test
```bash
npm test
```

## 📄 Lisans

Bu proje MIT lisansı altında lisanslanmıştır.

## 🤝 Katkıda Bulunma

1. Fork yapın
2. Feature branch oluşturun (`git checkout -b feature/AmazingFeature`)
3. Değişikliklerinizi commit edin (`git commit -m 'Add some AmazingFeature'`)
4. Branch'inizi push edin (`git push origin feature/AmazingFeature`)
5. Pull Request oluşturun

## 📞 İletişim

Proje hakkında sorularınız için issue açabilirsiniz.

---

## Java Backend (Spring Boot + PostgreSQL)

`BackendJava` dizininde Spring Boot tabanlı REST API bulunur.

### Çalıştırma

1. PostgreSQL veritabanı oluşturun ve bağlantı bilgilerini belirleyin:
   - Varsayılan URL: `jdbc:postgresql://localhost:5432/footbase`
   - Varsayılan kullanıcı: `postgres`
   - Varsayılan şifre: `postgres`
2. Ortam değişkenleri (opsiyonel):
   - `PORT` (default 8080)
   - `DATABASE_URL`
   - `DATABASE_USERNAME`
   - `DATABASE_PASSWORD`
3. Uygulamayı çalıştırın:
   ```bash
   cd BackendJava
   mvn spring-boot:run
   ```

### API Uçları
- GET `/api/players` veya `/api/oyuncular` (query: page,size,position,teamId,search)
- GET `/api/players/{id}` veya `/api/oyuncular/{id}`
- POST `/api/players` veya `/api/oyuncular`
- PUT `/api/players/{id}` veya `/api/oyuncular/{id}`
- DELETE `/api/players/{id}` veya `/api/oyuncular/{id}`

- GET `/api/teams` veya `/api/takimlar` (query: page,size)
- GET `/api/teams/{id}` veya `/api/takimlar/{id}`
- POST `/api/teams` veya `/api/takimlar`
- PUT `/api/teams/{id}` veya `/api/takimlar/{id}`
- DELETE `/api/teams/{id}` veya `/api/takimlar/{id}`

- GET `/api/matches` veya `/api/maclar` (query: page,size)
- GET `/api/matches/{id}` veya `/api/maclar/{id}`
- POST `/api/matches` veya `/api/maclar`
- PUT `/api/matches/{id}` veya `/api/maclar/{id}`
- DELETE `/api/matches/{id}` veya `/api/maclar/{id}`

Swagger UI: `/swagger-ui.html`