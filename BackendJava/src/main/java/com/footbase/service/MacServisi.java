package com.footbase.service;

import com.footbase.api.dto.ApiFixture;
import com.footbase.api.service.ApiFootballService;
import com.footbase.entity.Mac;
import com.footbase.entity.Takim;
import com.footbase.repository.MacRepository;
import com.footbase.repository.TakimRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class MacServisi {
    private static final Logger logger = LoggerFactory.getLogger(MacServisi.class);
    private final MacRepository macRepository;
    private final TakimRepository takimRepository;
    private final ApiFootballService apiFootballService;
    private final TakimServisi takimServisi;

    public MacServisi(MacRepository macRepository, TakimRepository takimRepository, ApiFootballService apiFootballService, TakimServisi takimServisi) {
        this.macRepository = macRepository;
        this.takimRepository = takimRepository;
        this.apiFootballService = apiFootballService;
        this.takimServisi = takimServisi;
    }

    @Transactional(readOnly = true)
    public Page<Mac> listele(Pageable pageable) { return macRepository.findAll(pageable); }

    @Transactional(readOnly = true)
    public Mac getir(Long id) { return macRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Maç bulunamadı")); }

    public Mac olustur(Mac mac) {
        if (mac.getEvSahibiTakim() == null || mac.getEvSahibiTakim().getId() == null || !takimRepository.existsById(mac.getEvSahibiTakim().getId())) {
            throw new NoSuchElementException("Ev sahibi takım bulunamadı");
        }
        if (mac.getDeplasmanTakimi() == null || mac.getDeplasmanTakimi().getId() == null || !takimRepository.existsById(mac.getDeplasmanTakimi().getId())) {
            throw new NoSuchElementException("Deplasman takımı bulunamadı");
        }
        return macRepository.save(mac);
    }

    public Mac guncelle(Long id, Mac veri) {
        Mac mevcut = getir(id);
        if (veri.getEvSahibiTakim() != null && veri.getEvSahibiTakim().getId() != null) {
            mevcut.setEvSahibiTakim(takimRepository.findById(veri.getEvSahibiTakim().getId()).orElseThrow(() -> new NoSuchElementException("Ev sahibi takım bulunamadı")));
        }
        if (veri.getDeplasmanTakimi() != null && veri.getDeplasmanTakimi().getId() != null) {
            mevcut.setDeplasmanTakimi(takimRepository.findById(veri.getDeplasmanTakimi().getId()).orElseThrow(() -> new NoSuchElementException("Deplasman takımı bulunamadı")));
        }
        mevcut.setTarih(veri.getTarih());
        mevcut.setMekan(veri.getMekan());
        mevcut.setLig(veri.getLig());
        mevcut.setSezon(veri.getSezon());
        mevcut.setDurum(veri.getDurum());
        mevcut.setSkorEv(veri.getSkorEv());
        mevcut.setSkorDep(veri.getSkorDep());
        mevcut.setSeyirci(veri.getSeyirci());
        mevcut.setHakemAdi(veri.getHakemAdi());
        mevcut.setHakemMilliyeti(veri.getHakemMilliyeti());
        return macRepository.save(mevcut);
    }

    public void sil(Long id) { macRepository.delete(getir(id)); }

    public void apiFootballdanMaclariCek(int leagueId, int season) {
        if (!apiFootballService.isEnabled()) {
            logger.warn("API-Football devre dışı, maçlar çekilemedi");
            return;
        }

        List<ApiFixture> apiFixtures = apiFootballService.getFixturesByLeague(leagueId, season);
        logger.info("API-Football'dan {} maç çekildi", apiFixtures.size());
        
        final int[] kaydedilen = {0};
        final int[] guncellenen = {0};
        
        for (ApiFixture apiFixture : apiFixtures) {
            try {
                if (apiFixture.getTeams() != null && apiFixture.getTeams().getHome() != null && apiFixture.getTeams().getAway() != null) {
                    // Önce API ID ile ara, bulunamazsa isimle ara
                    Takim evSahibiTakim = null;
                    if (apiFixture.getTeams().getHome().getId() > 0) {
                        evSahibiTakim = takimRepository.findByApiId(apiFixture.getTeams().getHome().getId())
                                .orElse(null);
                    }
                    if (evSahibiTakim == null) {
                        evSahibiTakim = takimRepository.findByAd(apiFixture.getTeams().getHome().getName())
                                .orElse(null);
                    }

                    Takim deplasmanTakimi = null;
                    if (apiFixture.getTeams().getAway().getId() > 0) {
                        deplasmanTakimi = takimRepository.findByApiId(apiFixture.getTeams().getAway().getId())
                                .orElse(null);
                    }
                    if (deplasmanTakimi == null) {
                        deplasmanTakimi = takimRepository.findByAd(apiFixture.getTeams().getAway().getName())
                                .orElse(null);
                    }

                    final Takim finalEvSahibiTakim = evSahibiTakim;
                    final Takim finalDeplasmanTakimi = deplasmanTakimi;

                    if (finalEvSahibiTakim != null && finalDeplasmanTakimi != null) {
                        Mac yeniMac = apiFootballService.convertToMac(apiFixture, finalEvSahibiTakim, finalDeplasmanTakimi);
                        
                        // Duplicate kontrolü - aynı takımlar ve tarih var mı?
                        macRepository.findByEvSahibiTakimAndDeplasmanTakimiAndTarih(
                                finalEvSahibiTakim, finalDeplasmanTakimi, yeniMac.getTarih())
                                .ifPresentOrElse(
                                        mevcutMac -> {
                                            // Mevcut maçı güncelle
                                            mevcutMac.setDurum(yeniMac.getDurum());
                                            mevcutMac.setSkorEv(yeniMac.getSkorEv());
                                            mevcutMac.setSkorDep(yeniMac.getSkorDep());
                                            mevcutMac.setSeyirci(yeniMac.getSeyirci());
                                            mevcutMac.setHakemAdi(yeniMac.getHakemAdi());
                                            macRepository.save(mevcutMac);
                                            guncellenen[0]++;
                                            logger.debug("Maç güncellendi: {} vs {}", finalEvSahibiTakim.getAd(), finalDeplasmanTakimi.getAd());
                                        },
                                        () -> {
                                            // Yeni maç kaydet
                                            macRepository.save(yeniMac);
                                            kaydedilen[0]++;
                                            logger.info("Yeni maç kaydedildi: {} vs {}", finalEvSahibiTakim.getAd(), finalDeplasmanTakimi.getAd());
                                        }
                                );
                    } else {
                        logger.debug("Takım bulunamadı: Ev Sahibi={}, Deplasman={}", 
                                apiFixture.getTeams().getHome() != null ? apiFixture.getTeams().getHome().getName() : "null",
                                apiFixture.getTeams().getAway() != null ? apiFixture.getTeams().getAway().getName() : "null");
                    }
                }
            } catch (Exception e) {
                logger.error("Maç kaydedilirken hata: {}", e.getMessage(), e);
            }
        }
        
        logger.info("Maç çekme işlemi tamamlandı: {} yeni, {} güncellendi", kaydedilen[0], guncellenen[0]);
    }

    @Transactional
    public void anlikMacGuncelle(int leagueId, int season) {
        if (!apiFootballService.isEnabled()) {
            logger.debug("API-Football devre dışı, anlık güncelleme yapılamadı");
            return;
        }

        try {
            // Eğer veritabanında takım yoksa, önce takımları çek
            long takimSayisi = takimRepository.count();
            if (takimSayisi == 0) {
                logger.info("Veritabanında takım yok, önce takımlar çekiliyor...");
                takimServisi.apiFootballdanTakimlariCek(leagueId, season);
            }
            
            logger.info("Anlık maç güncelleme başlatılıyor: League={}, Season={}", leagueId, season);
            List<ApiFixture> apiFixtures = apiFootballService.getFixturesByLeague(leagueId, season);
            
            if (apiFixtures == null || apiFixtures.isEmpty()) {
                logger.warn("API-Football'dan maç verisi alınamadı");
                return;
            }
            
            for (ApiFixture apiFixture : apiFixtures) {
                try {
                    if (apiFixture != null && apiFixture.getTeams() != null && apiFixture.getTeams().getHome() != null && apiFixture.getTeams().getAway() != null) {
                        // Önce API ID ile ara, bulunamazsa isimle ara
                        Takim evSahibiTakim = null;
                        if (apiFixture.getTeams().getHome().getId() > 0) {
                            evSahibiTakim = takimRepository.findByApiId(apiFixture.getTeams().getHome().getId())
                                    .orElse(null);
                        }
                        if (evSahibiTakim == null) {
                            evSahibiTakim = takimRepository.findByAd(apiFixture.getTeams().getHome().getName())
                                    .orElse(null);
                        }

                        Takim deplasmanTakimi = null;
                        if (apiFixture.getTeams().getAway().getId() > 0) {
                            deplasmanTakimi = takimRepository.findByApiId(apiFixture.getTeams().getAway().getId())
                                    .orElse(null);
                        }
                        if (deplasmanTakimi == null) {
                            deplasmanTakimi = takimRepository.findByAd(apiFixture.getTeams().getAway().getName())
                                    .orElse(null);
                        }

                        final Takim finalEvSahibiTakim = evSahibiTakim;
                        final Takim finalDeplasmanTakimi = deplasmanTakimi;

                        if (finalEvSahibiTakim != null && finalDeplasmanTakimi != null) {
                            Mac yeniMac = apiFootballService.convertToMac(apiFixture, finalEvSahibiTakim, finalDeplasmanTakimi);
                            
                            macRepository.findByEvSahibiTakimAndDeplasmanTakimiAndTarih(
                                    finalEvSahibiTakim, finalDeplasmanTakimi, yeniMac.getTarih())
                                    .ifPresentOrElse(
                                            mevcutMac -> {
                                                mevcutMac.setDurum(yeniMac.getDurum());
                                                mevcutMac.setSkorEv(yeniMac.getSkorEv());
                                                mevcutMac.setSkorDep(yeniMac.getSkorDep());
                                                mevcutMac.setSeyirci(yeniMac.getSeyirci());
                                                macRepository.save(mevcutMac);
                                                logger.debug("Maç güncellendi: {} vs {}", finalEvSahibiTakim.getAd(), finalDeplasmanTakimi.getAd());
                                            },
                                            () -> {
                                                macRepository.save(yeniMac);
                                                logger.debug("Yeni maç eklendi: {} vs {}", finalEvSahibiTakim.getAd(), finalDeplasmanTakimi.getAd());
                                            }
                                    );
                        } else {
                            logger.debug("Takım bulunamadı: Ev Sahibi={}, Deplasman={}", 
                                    apiFixture.getTeams().getHome() != null ? apiFixture.getTeams().getHome().getName() : "null",
                                    apiFixture.getTeams().getAway() != null ? apiFixture.getTeams().getAway().getName() : "null");
                        }
                    }
                } catch (Exception e) {
                    logger.error("Maç güncellenirken hata: {}", e.getMessage(), e);
                }
            }
            logger.info("Anlık maç güncelleme tamamlandı");
        } catch (Exception e) {
            logger.error("Anlık maç güncelleme hatası", e);
        }
    }
}


