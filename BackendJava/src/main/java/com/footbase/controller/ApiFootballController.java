package com.footbase.controller;

import com.footbase.api.service.ApiFootballService;
import com.footbase.service.CsvImportServisi;
import com.footbase.service.MacServisi;
import com.footbase.service.OyuncuServisi;
import com.footbase.service.TakimServisi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/api-football")
public class ApiFootballController {
    private final ApiFootballService apiFootballService;
    private final TakimServisi takimServisi;
    private final OyuncuServisi oyuncuServisi;
    private final MacServisi macServisi;
    private final CsvImportServisi csvImportServisi;

    public ApiFootballController(ApiFootballService apiFootballService, TakimServisi takimServisi,
                                 OyuncuServisi oyuncuServisi, MacServisi macServisi,
                                 CsvImportServisi csvImportServisi) {
        this.apiFootballService = apiFootballService;
        this.takimServisi = takimServisi;
        this.oyuncuServisi = oyuncuServisi;
        this.macServisi = macServisi;
        this.csvImportServisi = csvImportServisi;
    }

    @GetMapping("/durum")
    public ResponseEntity<?> durum() {
        return ResponseEntity.ok().body(java.util.Map.of(
                "aktif", apiFootballService.isEnabled(),
                "mesaj", apiFootballService.isEnabled() ? "API-Football aktif" : "API-Football devre dışı"
        ));
    }

    @PostMapping("/takimlar/cek")
    public ResponseEntity<?> takimlariCek(@RequestParam int leagueId, @RequestParam int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }

        try {
            takimServisi.apiFootballdanTakimlariCek(leagueId, season);
            return ResponseEntity.ok().body(java.util.Map.of("mesaj", "Takımlar başarıyla çekildi"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @PostMapping("/oyuncular/cek")
    public ResponseEntity<?> oyunculariCek(@RequestParam Long takimId, @RequestParam int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }

        try {
            oyuncuServisi.apiFootballdanOyunculariCek(takimId, season);
            return ResponseEntity.ok().body(java.util.Map.of("mesaj", "Oyuncular başarıyla çekildi"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @PostMapping("/maclar/cek")
    public ResponseEntity<?> maclariCek(@RequestParam int leagueId, @RequestParam int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }

        try {
            macServisi.apiFootballdanMaclariCek(leagueId, season);
            return ResponseEntity.ok().body(java.util.Map.of("mesaj", "Maçlar başarıyla çekildi"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/test")
    public ResponseEntity<?> test() {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("aktif", false, "mesaj", "API-Football devre dışı"));
        }

        try {
            // Test için 203 (Süper Lig) ve 2024 sezonu
            java.util.List<com.footbase.api.dto.ApiTeam> teams = apiFootballService.getTeamsByLeague(203, 2024);
            return ResponseEntity.ok().body(java.util.Map.of(
                    "aktif", true,
                    "takimSayisi", teams != null ? teams.size() : 0,
                    "mesaj", (teams == null || teams.isEmpty()) ? "API'den veri gelmedi" : teams.size() + " takım çekildi"
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of(
                    "aktif", true,
                    "hata", e.getMessage() != null ? e.getMessage() : "Bilinmeyen hata",
                    "mesaj", "API testi başarısız"
            ));
        }
    }

    @PostMapping("/tum-veriyi-cek")
    public ResponseEntity<?> tumVeriyiCek(@RequestParam(defaultValue = "203") int leagueId, 
                                         @RequestParam(defaultValue = "2024") int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }

        try {
            java.util.Map<String, Object> sonuc = new java.util.HashMap<>();
            
            // 1. Takımları çek
            logger.info("Takımlar çekiliyor... (League: {}, Season: {})", leagueId, season);
            takimServisi.apiFootballdanTakimlariCek(leagueId, season);
            long takimSayisi = takimServisi.listele(org.springframework.data.domain.Pageable.unpaged()).getTotalElements();
            sonuc.put("takimSayisi", takimSayisi);
            sonuc.put("takimMesaj", takimSayisi + " takım çekildi");
            
            // 2. Her takım için oyuncuları çek
            logger.info("Oyuncular çekiliyor...");
            java.util.List<com.footbase.entity.Takim> takimlar = takimServisi.listele(org.springframework.data.domain.Pageable.unpaged()).getContent();
            for (com.footbase.entity.Takim takim : takimlar) {
                try {
                    oyuncuServisi.apiFootballdanOyunculariCek(takim.getId(), season);
                    // Rate limiting için kısa bekleme
                    Thread.sleep(100);
                } catch (Exception e) {
                    logger.error("Takım {} için oyuncu çekme hatası: {}", takim.getId(), e.getMessage());
                }
            }
            long oyuncuSayisi = oyuncuServisi.listele(null, null, null, org.springframework.data.domain.Pageable.unpaged()).getTotalElements();
            sonuc.put("oyuncuSayisi", oyuncuSayisi);
            sonuc.put("oyuncuMesaj", oyuncuSayisi + " oyuncu çekildi");
            
            // 3. Maçları çek
            logger.info("Maçlar çekiliyor...");
            macServisi.apiFootballdanMaclariCek(leagueId, season);
            long macSayisi = macServisi.listele(org.springframework.data.domain.Pageable.unpaged()).getTotalElements();
            sonuc.put("macSayisi", macSayisi);
            sonuc.put("macMesaj", macSayisi + " maç çekildi");
            
            sonuc.put("mesaj", "Tüm veriler başarıyla çekildi");
            sonuc.put("basari", true);
            
            return ResponseEntity.ok().body(sonuc);
        } catch (Exception e) {
            logger.error("Tüm veri çekme hatası", e);
            return ResponseEntity.internalServerError().body(java.util.Map.of(
                    "hata", e.getMessage() != null ? e.getMessage() : "Bilinmeyen hata",
                    "mesaj", "Veri çekme işlemi başarısız",
                    "basari", false
            ));
        }
    }
    
    @PostMapping("/csv-yukle")
    public ResponseEntity<?> csvYukle(@RequestParam(required = false) String dosyaYolu) {
        try {
            // Eğer dosya yolu verilmemişse varsayılan yolu kullan
            if (dosyaYolu == null || dosyaYolu.isEmpty()) {
                // Proje root dizinindeki CSV dosyası
                String userDir = System.getProperty("user.dir");
                // BackendJava klasöründeyse bir üst dizine çık
                if (userDir.endsWith("BackendJava")) {
                    userDir = userDir.substring(0, userDir.lastIndexOf("BackendJava"));
                }
                dosyaYolu = java.nio.file.Paths.get(userDir, "players_players-statistics_get-players-statistics-for-current-seasons.csv").toString();
            }
            
            logger.info("CSV dosyası yükleniyor: {}", dosyaYolu);
            java.util.Map<String, Object> sonuc = csvImportServisi.csvdenOyunculariYukle(dosyaYolu);
            
            return ResponseEntity.ok().body(sonuc);
        } catch (Exception e) {
            logger.error("CSV yükleme hatası", e);
            return ResponseEntity.internalServerError().body(java.util.Map.of(
                    "basari", false,
                    "hata", e.getMessage() != null ? e.getMessage() : "Bilinmeyen hata",
                    "mesaj", "CSV yükleme işlemi başarısız"
            ));
        }
    }

    @GetMapping("/ligler")
    public ResponseEntity<?> ligleriGetir(@RequestParam(required = false) Integer country,
                                         @RequestParam(required = false) Integer season,
                                         @RequestParam(required = false) Integer team,
                                         @RequestParam(required = false) String type,
                                         @RequestParam(required = false) String current) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiLeague> ligler = apiFootballService.getLeagues(country, season, team, type, current);
            return ResponseEntity.ok().body(java.util.Map.of("ligler", ligler, "sayi", ligler.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/puan-durumu")
    public ResponseEntity<?> puanDurumuGetir(@RequestParam int leagueId, @RequestParam int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiStanding> puanDurumu = apiFootballService.getStandings(leagueId, season);
            return ResponseEntity.ok().body(java.util.Map.of("puanDurumu", puanDurumu));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/transferler")
    public ResponseEntity<?> transferleriGetir(@RequestParam int playerId) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiTransfer> transferler = apiFootballService.getTransfers(playerId);
            return ResponseEntity.ok().body(java.util.Map.of("transferler", transferler, "sayi", transferler.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/teknik-direktorler")
    public ResponseEntity<?> teknikDirektorleriGetir(@RequestParam(required = false) Integer team,
                                                       @RequestParam(required = false) Integer league) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiCoach> teknikDirektorler = apiFootballService.getCoaches(team, league);
            return ResponseEntity.ok().body(java.util.Map.of("teknikDirektorler", teknikDirektorler, "sayi", teknikDirektorler.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/sakatliklar")
    public ResponseEntity<?> sakatliklariGetir(@RequestParam(required = false) Integer fixture,
                                                @RequestParam(required = false) Integer team,
                                                @RequestParam(required = false) Integer player,
                                                @RequestParam(required = false) Integer league,
                                                @RequestParam(required = false) Integer season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiInjury> sakatliklar = apiFootballService.getInjuries(fixture, team, player, league, season);
            return ResponseEntity.ok().body(java.util.Map.of("sakatliklar", sakatliklar, "sayi", sakatliklar.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/gol-krallari")
    public ResponseEntity<?> golKrallariGetir(@RequestParam int leagueId, @RequestParam int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiTopScorer> golKrallari = apiFootballService.getTopScorers(leagueId, season);
            return ResponseEntity.ok().body(java.util.Map.of("golKrallari", golKrallari, "sayi", golKrallari.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/asist-krallari")
    public ResponseEntity<?> asistKrallariGetir(@RequestParam int leagueId, @RequestParam int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiTopAssist> asistKrallari = apiFootballService.getTopAssists(leagueId, season);
            return ResponseEntity.ok().body(java.util.Map.of("asistKrallari", asistKrallari, "sayi", asistKrallari.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/maclar/tarih")
    public ResponseEntity<?> maclariTariheGoreGetir(@RequestParam String date) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiFixture> maclar = apiFootballService.getFixturesByDate(date);
            return ResponseEntity.ok().body(java.util.Map.of("maclar", maclar, "sayi", maclar.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }

    @GetMapping("/maclar/takim")
    public ResponseEntity<?> maclariTakimaGoreGetir(@RequestParam int teamId, @RequestParam int season) {
        if (!apiFootballService.isEnabled()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("hata", "API-Football devre dışı"));
        }
        try {
            java.util.List<com.footbase.api.dto.ApiFixture> maclar = apiFootballService.getFixturesByTeam(teamId, season);
            return ResponseEntity.ok().body(java.util.Map.of("maclar", maclar, "sayi", maclar.size()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(java.util.Map.of("hata", e.getMessage()));
        }
    }
    
    private static final Logger logger = LoggerFactory.getLogger(ApiFootballController.class);
}

