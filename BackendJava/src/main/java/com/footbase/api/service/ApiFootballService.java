package com.footbase.api.service;

import com.footbase.api.dto.*;
import com.footbase.config.ApiFootballConfig;
import com.footbase.entity.Mac;
import com.footbase.entity.Oyuncu;
import com.footbase.entity.Takim;
import com.footbase.entity.Oyuncu.Pozisyon;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class ApiFootballService {
    private static final Logger logger = LoggerFactory.getLogger(ApiFootballService.class);
    private final WebClient webClient;
    private final ApiFootballConfig config;

    public ApiFootballService(ApiFootballConfig config) {
        this.config = config;
        this.webClient = WebClient.builder()
                .baseUrl(config.getBaseUrl())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader("x-apisports-key", config.getApiKey())
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024))
                .build();
    }

    public boolean isEnabled() {
        return config.isEnabled() && !config.getApiKey().equals("YOUR_API_KEY_HERE");
    }

    public List<ApiTeam> getTeamsByLeague(int leagueId, int season) {
        if (!isEnabled()) {
            logger.warn("API-Football devre dışı veya API key ayarlanmamış");
            return new ArrayList<>();
        }

        try {
            logger.info("API-Football isteği gönderiliyor: league={}, season={}, baseUrl={}", leagueId, season, config.getBaseUrl());
            String requestUrl = config.getBaseUrl() + "/teams?league=" + leagueId + "&season=" + season;
            logger.info("Request URL: {}", requestUrl);
            
            ApiFootballResponse<ApiTeam> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/teams")
                            .queryParam("league", leagueId)
                            .queryParam("season", season)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiTeam>>() {})
                    .block();
            
            logger.info("API-Football yanıtı alındı: response={}, results={}", response != null ? "not null" : "null", 
                    response != null ? response.getResults() : "N/A");

            if (response != null) {
                if (response.getErrors() != null && !response.getErrors().isEmpty()) {
                    logger.error("API-Football hataları: {}", response.getErrors());
                    for (String error : response.getErrors()) {
                        logger.error("  - {}", error);
                    }
                }
                if (response.getResponse() != null && !response.getResponse().isEmpty()) {
                    logger.info("API-Football'dan {} takım çekildi (results: {})", response.getResponse().size(), response.getResults());
                    return response.getResponse();
                } else {
                    logger.warn("API-Football response null veya boş (results: {}, response size: {})", 
                            response.getResults(), 
                            response.getResponse() != null ? response.getResponse().size() : 0);
                    if (response.getResults() == 0) {
                        logger.warn("API'den 0 sonuç döndü. API key geçerli mi? Rate limit aşıldı mı?");
                    }
                }
            } else {
                logger.error("API-Football response tamamen null");
            }
        } catch (WebClientResponseException e) {
            logger.error("API-Football HTTP hatası: Status={}, Body={}", e.getStatusCode(), e.getResponseBodyAsString());
            logger.error("Response Headers: {}", e.getHeaders());
        } catch (Exception e) {
            logger.error("API-Football bağlantı hatası", e);
            logger.error("Exception details: {}", e.getMessage(), e);
        }

        return new ArrayList<>();
    }

    public List<ApiPlayer> getPlayersByTeam(int teamId, int season) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }

        try {
            ApiFootballResponse<ApiPlayer> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/players")
                            .queryParam("team", teamId)
                            .queryParam("season", season)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiPlayer>>() {})
                    .block();

            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} oyuncu çekildi", response.getResponse().size());
                return response.getResponse();
            }
        } catch (WebClientResponseException e) {
            logger.error("API-Football hatası: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
        } catch (Exception e) {
            logger.error("API-Football bağlantı hatası", e);
        }

        return new ArrayList<>();
    }

    public List<ApiFixture> getFixturesByLeague(int leagueId, int season) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }

        try {
            ApiFootballResponse<ApiFixture> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/fixtures")
                            .queryParam("league", leagueId)
                            .queryParam("season", season)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiFixture>>() {})
                    .block();

            if (response != null) {
                if (response.getErrors() != null && !response.getErrors().isEmpty()) {
                    logger.error("API-Football hataları: {}", response.getErrors());
                }
                if (response.getResponse() != null) {
                    logger.info("API-Football'dan {} maç çekildi (results: {})", response.getResponse().size(), response.getResults());
                    return response.getResponse();
                } else {
                    logger.warn("API-Football response null veya boş (results: {})", response.getResults());
                }
            } else {
                logger.error("API-Football response tamamen null");
            }
        } catch (WebClientResponseException e) {
            logger.error("API-Football hatası: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
        } catch (Exception e) {
            logger.error("API-Football bağlantı hatası", e);
        }

        return new ArrayList<>();
    }

    public Takim convertToTakim(ApiTeam apiTeam) {
        Takim takim = new Takim();
        if (apiTeam.getTeam() != null) {
            takim.setAd(apiTeam.getTeam().getName() != null ? apiTeam.getTeam().getName() : "Bilinmeyen Takım");
            takim.setUlke(apiTeam.getTeam().getCountry() != null ? apiTeam.getTeam().getCountry() : "Bilinmeyen");
            takim.setKurulusYili(apiTeam.getTeam().getFounded() > 0 ? apiTeam.getTeam().getFounded() : 1900);
            takim.setLogo(apiTeam.getTeam().getLogo());
            takim.setApiId(apiTeam.getTeam().getId());
        } else {
            takim.setAd("Bilinmeyen Takım");
            takim.setUlke("Bilinmeyen");
            takim.setKurulusYili(1900);
        }
        
        if (apiTeam.getVenue() != null) {
            takim.setStadyumAdi(apiTeam.getVenue().getName() != null ? apiTeam.getVenue().getName() : "Bilinmeyen Stadyum");
            takim.setStadyumKapasitesi(apiTeam.getVenue().getCapacity() > 0 ? apiTeam.getVenue().getCapacity() : 10000);
            takim.setSehir(apiTeam.getVenue().getCity() != null ? apiTeam.getVenue().getCity() : "Bilinmeyen Şehir");
        } else {
            takim.setStadyumAdi("Bilinmeyen Stadyum");
            takim.setStadyumKapasitesi(10000);
            takim.setSehir("Bilinmeyen Şehir");
        }
        
        // API'de olmayan alanlar için varsayılan değerler
        takim.setRenkBirincil("#000000");
        takim.setRenkIkincil("#FFFFFF");
        takim.setTeknikDirektorAdi("Bilinmiyor");
        takim.setTeknikDirektorMilliyeti("Bilinmiyor");
        takim.setAktif(true);
        return takim;
    }

    public Oyuncu convertToOyuncu(ApiPlayer apiPlayer, Takim takim) {
        Oyuncu oyuncu = new Oyuncu();
        if (apiPlayer.getPlayer() != null) {
            oyuncu.setAd(apiPlayer.getPlayer().getName());
            oyuncu.setYas(apiPlayer.getPlayer().getAge() > 0 ? apiPlayer.getPlayer().getAge() : 25);
            oyuncu.setMilliyet(apiPlayer.getPlayer().getNationality() != null ? apiPlayer.getPlayer().getNationality() : "Bilinmiyor");
            oyuncu.setGorsel(apiPlayer.getPlayer().getPhoto());
            oyuncu.setApiId(apiPlayer.getPlayer().getId());
        }
        oyuncu.setTakim(takim);
        oyuncu.setAktif(true);
        
        // Forma numarası API'den gelmediği için varsayılan değer
        oyuncu.setFormaNumarasi(99);

        if (apiPlayer.getStatistics() != null && apiPlayer.getStatistics().length > 0) {
            ApiPlayer.Statistics stats = apiPlayer.getStatistics()[0];
            if (stats.getGames() != null) {
                oyuncu.setMaclar(stats.getGames().getAppearances());
                oyuncu.setPozisyon(mapPosition(stats.getGames().getPosition()));
            }
            if (stats.getGoals() != null) {
                oyuncu.setGoller(stats.getGoals().getTotal());
                oyuncu.setAsistler(stats.getGoals().getAssists());
            }
            if (stats.getCards() != null) {
                oyuncu.setSariKartlar(stats.getCards().getYellow());
                oyuncu.setKirmiziKartlar(stats.getCards().getRed());
            }
        } else {
            // İstatistik yoksa varsayılan değerler
            oyuncu.setPozisyon(Pozisyon.ORTA_SAHA);
            oyuncu.setMaclar(0);
            oyuncu.setGoller(0);
            oyuncu.setAsistler(0);
            oyuncu.setSariKartlar(0);
            oyuncu.setKirmiziKartlar(0);
        }

        return oyuncu;
    }

    public Mac convertToMac(ApiFixture apiFixture, Takim evSahibiTakim, Takim deplasmanTakimi) {
        Mac mac = new Mac();
        
        if (apiFixture.getFixture() != null) {
            mac.setApiId(apiFixture.getFixture().getId());
            mac.setTarih(parseDate(apiFixture.getFixture().getDate()));
            mac.setMekan(apiFixture.getFixture().getVenue() != null && apiFixture.getFixture().getVenue().getName() != null 
                    ? apiFixture.getFixture().getVenue().getName() 
                    : "Bilinmeyen Stadyum");
            mac.setHakemAdi(apiFixture.getFixture().getReferee() != null && !apiFixture.getFixture().getReferee().isEmpty()
                    ? apiFixture.getFixture().getReferee()
                    : "Bilinmiyor");
        } else {
            mac.setTarih(OffsetDateTime.now());
            mac.setMekan("Bilinmeyen Stadyum");
            mac.setHakemAdi("Bilinmiyor");
        }
        
        if (apiFixture.getLeague() != null) {
            mac.setLig(apiFixture.getLeague().getName() != null && !apiFixture.getLeague().getName().isEmpty()
                    ? apiFixture.getLeague().getName()
                    : "Bilinmeyen Lig");
            mac.setSezon(String.valueOf(apiFixture.getLeague().getSeason() > 0 
                    ? apiFixture.getLeague().getSeason() 
                    : 2024));
        } else {
            mac.setLig("Bilinmeyen Lig");
            mac.setSezon("2024");
        }
        
        if (apiFixture.getGoals() != null) {
            mac.setSkorEv(apiFixture.getGoals().getHome());
            mac.setSkorDep(apiFixture.getGoals().getAway());
        } else {
            mac.setSkorEv(0);
            mac.setSkorDep(0);
        }
        
        // Seyirci sayısı
        if (apiFixture.getFixture() != null && apiFixture.getFixture().getVenue() != null) {
            // API'de seyirci bilgisi genelde fixture içinde değil, null bırakabiliriz
            mac.setSeyirci(null);
        }
        
        mac.setEvSahibiTakim(evSahibiTakim);
        mac.setDeplasmanTakimi(deplasmanTakimi);
        mac.setDurum(mapStatus(apiFixture.getFixture() != null ? apiFixture.getFixture().getStatus() : null));
        mac.setHakemMilliyeti("Bilinmiyor"); // API'de bu bilgi genelde yok
        return mac;
    }

    private Pozisyon mapPosition(String position) {
        if (position == null || position.isBlank()) return Pozisyon.ORTA_SAHA;
        String posUpper = position.toUpperCase().trim();
        // Goalkeeper pozisyonları
        if (posUpper.contains("GOALKEEPER") || posUpper.contains("GK") || posUpper.equals("G") || 
            posUpper.contains("KEEPER") || posUpper.contains("GOAL")) {
            return Pozisyon.KALECI;
        }
        // Defender pozisyonları
        if (posUpper.contains("DEFENDER") || posUpper.contains("DEF") || posUpper.equals("D") ||
            posUpper.contains("BACK") || posUpper.contains("CB") || posUpper.contains("LB") || 
            posUpper.contains("RB") || posUpper.contains("SW") || posUpper.contains("LWB") || 
            posUpper.contains("RWB")) {
            return Pozisyon.DEFANS;
        }
        // Forward/Attacker pozisyonları
        if (posUpper.contains("FORWARD") || posUpper.contains("ATTACKER") || posUpper.equals("F") ||
            posUpper.contains("ATT") || posUpper.contains("ST") || posUpper.contains("CF") ||
            posUpper.contains("LW") || posUpper.contains("RW") || posUpper.contains("SS")) {
            return Pozisyon.FORVET;
        }
        // Midfielder pozisyonları (varsayılan)
        if (posUpper.contains("MIDFIELDER") || posUpper.contains("MID") || posUpper.equals("M") ||
            posUpper.contains("CM") || posUpper.contains("DM") || posUpper.contains("AM") ||
            posUpper.contains("LM") || posUpper.contains("RM") || posUpper.contains("CDM") ||
            posUpper.contains("CAM") || posUpper.contains("LAM") || posUpper.contains("RAM")) {
            return Pozisyon.ORTA_SAHA;
        }
        // Varsayılan
        return Pozisyon.ORTA_SAHA;
    }

    private Mac.Durum mapStatus(String status) {
        if (status == null) return Mac.Durum.PLANLANAN;
        return switch (status.toUpperCase()) {
            case "FT", "AET", "PEN" -> Mac.Durum.BITTI;
            case "NS" -> Mac.Durum.PLANLANAN;
            case "LIVE", "HT", "1H", "2H", "ET", "P", "BT", "INT" -> Mac.Durum.CANLI;
            case "CANC", "ABAN", "AWARDED", "WO" -> Mac.Durum.IPTAL;
            case "SUSP" -> Mac.Durum.ERTELENDI;
            default -> Mac.Durum.PLANLANAN;
        };
    }

    private OffsetDateTime parseDate(String dateStr) {
        if (dateStr == null) return OffsetDateTime.now();
        try {
            return OffsetDateTime.parse(dateStr, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        } catch (Exception e) {
            logger.warn("Tarih parse edilemedi: {}", dateStr);
            return OffsetDateTime.now();
        }
    }

    // Leagues endpoint
    public List<ApiLeague> getLeagues(Integer country, Integer season, Integer team, String type, String current) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            var uriBuilder = webClient.get().uri(uriBuilder1 -> {
                var builder = uriBuilder1.path("/leagues");
                if (country != null) builder.queryParam("country", country);
                if (season != null) builder.queryParam("season", season);
                if (team != null) builder.queryParam("team", team);
                if (type != null) builder.queryParam("type", type);
                if (current != null) builder.queryParam("current", current);
                return builder.build();
            });
            ApiFootballResponse<ApiLeague> response = uriBuilder
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiLeague>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} lig çekildi", response.getResponse().size());
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football lig çekme hatası", e);
        }
        return new ArrayList<>();
    }

    // Standings endpoint
    public List<ApiStanding> getStandings(int leagueId, int season) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            ApiFootballResponse<ApiStanding> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/standings")
                            .queryParam("league", leagueId)
                            .queryParam("season", season)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiStanding>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan puan durumu çekildi");
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football puan durumu çekme hatası", e);
        }
        return new ArrayList<>();
    }

    // Transfers endpoint
    public List<ApiTransfer> getTransfers(int playerId) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            ApiFootballResponse<ApiTransfer> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/transfers")
                            .queryParam("player", playerId)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiTransfer>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} transfer çekildi", response.getResponse().size());
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football transfer çekme hatası", e);
        }
        return new ArrayList<>();
    }

    // Coaches endpoint
    public List<ApiCoach> getCoaches(Integer team, Integer league) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            var uriBuilder = webClient.get().uri(uriBuilder1 -> {
                var builder = uriBuilder1.path("/coaches");
                if (team != null) builder.queryParam("team", team);
                if (league != null) builder.queryParam("league", league);
                return builder.build();
            });
            ApiFootballResponse<ApiCoach> response = uriBuilder
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiCoach>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} teknik direktör çekildi", response.getResponse().size());
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football teknik direktör çekme hatası", e);
        }
        return new ArrayList<>();
    }

    // Injuries endpoint
    public List<ApiInjury> getInjuries(Integer fixture, Integer team, Integer player, Integer league, Integer season) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            var uriBuilder = webClient.get().uri(uriBuilder1 -> {
                var builder = uriBuilder1.path("/injuries");
                if (fixture != null) builder.queryParam("fixture", fixture);
                if (team != null) builder.queryParam("team", team);
                if (player != null) builder.queryParam("player", player);
                if (league != null) builder.queryParam("league", league);
                if (season != null) builder.queryParam("season", season);
                return builder.build();
            });
            ApiFootballResponse<ApiInjury> response = uriBuilder
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiInjury>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} sakatlık çekildi", response.getResponse().size());
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football sakatlık çekme hatası", e);
        }
        return new ArrayList<>();
    }

    // Top Scorers endpoint
    public List<ApiTopScorer> getTopScorers(int leagueId, int season) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            ApiFootballResponse<ApiTopScorer> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/players/topscorers")
                            .queryParam("league", leagueId)
                            .queryParam("season", season)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiTopScorer>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} gol kralı çekildi", response.getResponse().size());
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football gol kralı çekme hatası", e);
        }
        return new ArrayList<>();
    }

    // Top Assists endpoint
    public List<ApiTopAssist> getTopAssists(int leagueId, int season) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            ApiFootballResponse<ApiTopAssist> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/players/topassists")
                            .queryParam("league", leagueId)
                            .queryParam("season", season)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiTopAssist>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} asist kralı çekildi", response.getResponse().size());
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football asist kralı çekme hatası", e);
        }
        return new ArrayList<>();
    }

    // Fixtures by date
    public List<ApiFixture> getFixturesByDate(String date) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            ApiFootballResponse<ApiFixture> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/fixtures")
                            .queryParam("date", date)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiFixture>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} maç çekildi (tarih: {})", response.getResponse().size(), date);
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football maç çekme hatası (tarih: {})", date, e);
        }
        return new ArrayList<>();
    }

    // Fixtures by team
    public List<ApiFixture> getFixturesByTeam(int teamId, int season) {
        if (!isEnabled()) {
            return new ArrayList<>();
        }
        try {
            ApiFootballResponse<ApiFixture> response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/fixtures")
                            .queryParam("team", teamId)
                            .queryParam("season", season)
                            .build())
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiFootballResponse<ApiFixture>>() {})
                    .block();
            if (response != null && response.getResponse() != null) {
                logger.info("API-Football'dan {} maç çekildi (takım: {})", response.getResponse().size(), teamId);
                return response.getResponse();
            }
        } catch (Exception e) {
            logger.error("API-Football maç çekme hatası (takım: {})", teamId, e);
        }
        return new ArrayList<>();
    }
}

