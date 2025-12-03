package com.footbase.scheduler;

import com.footbase.api.service.ApiFootballService;
import com.footbase.service.MacServisi;
import com.footbase.service.OyuncuServisi;
import com.footbase.service.TakimServisi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "api-football.enabled", havingValue = "true")
public class ApiFootballScheduler {
    private static final Logger logger = LoggerFactory.getLogger(ApiFootballScheduler.class);
    private final ApiFootballService apiFootballService;
    private final TakimServisi takimServisi;
    private final OyuncuServisi oyuncuServisi;
    private final MacServisi macServisi;

    private static final int SUPER_LIG_ID = 203;
    private static final int CURRENT_SEASON = 2024;

    public ApiFootballScheduler(ApiFootballService apiFootballService, TakimServisi takimServisi,
                                 OyuncuServisi oyuncuServisi, MacServisi macServisi) {
        this.apiFootballService = apiFootballService;
        this.takimServisi = takimServisi;
        this.oyuncuServisi = oyuncuServisi;
        this.macServisi = macServisi;
    }

    // Her saat başı güncelleme (0 dakika, her saat)
    @Scheduled(cron = "0 0 * * * ?")
    public void saatlikVeriGuncelle() {
        if (!apiFootballService.isEnabled()) {
            return;
        }

        logger.info("API-Football'dan saatlik veri güncelleme başlatılıyor...");
        
        try {
            // 1. Takımları güncelle
            logger.info("Takımlar güncelleniyor...");
            takimServisi.apiFootballdanTakimlariCek(SUPER_LIG_ID, CURRENT_SEASON);
            logger.info("Takımlar güncellendi");
            
            // 2. Maçları güncelle
            logger.info("Maçlar güncelleniyor...");
            macServisi.apiFootballdanMaclariCek(SUPER_LIG_ID, CURRENT_SEASON);
            logger.info("Maçlar güncellendi");
            
            // 3. Her takım için oyuncuları güncelle (rate limiting için kısa bekleme ile)
            logger.info("Oyuncular güncelleniyor...");
            takimServisi.listele(org.springframework.data.domain.Pageable.unpaged())
                    .getContent()
                    .forEach(takim -> {
                        try {
                            oyuncuServisi.apiFootballdanOyunculariCek(takim.getId(), CURRENT_SEASON);
                            // Rate limiting için kısa bekleme
                            Thread.sleep(100);
                        } catch (Exception e) {
                            logger.error("Takım {} için oyuncu güncelleme hatası", takim.getId(), e);
                        }
                    });
            logger.info("Oyuncular güncellendi");
            
            logger.info("Saatlik veri güncelleme tamamlandı");
        } catch (Exception e) {
            logger.error("Saatlik veri güncelleme hatası", e);
        }
    }
}

