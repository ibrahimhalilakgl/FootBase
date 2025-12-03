package com.footbase.service;

import com.footbase.api.dto.ApiPlayer;
import com.footbase.api.service.ApiFootballService;
import com.footbase.entity.Oyuncu;
import com.footbase.entity.Oyuncu.Pozisyon;
import com.footbase.entity.Takim;
import com.footbase.repository.OyuncuRepository;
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
public class OyuncuServisi {
    private static final Logger logger = LoggerFactory.getLogger(OyuncuServisi.class);
    private final OyuncuRepository oyuncuRepository;
    private final TakimRepository takimRepository;
    private final ApiFootballService apiFootballService;

    public OyuncuServisi(OyuncuRepository oyuncuRepository, TakimRepository takimRepository, ApiFootballService apiFootballService) {
        this.oyuncuRepository = oyuncuRepository;
        this.takimRepository = takimRepository;
        this.apiFootballService = apiFootballService;
    }

    @Transactional(readOnly = true)
    public Page<Oyuncu> listele(Pozisyon pozisyon, Long takimId, String arama, Pageable pageable) {
        // Fetch join ile takım bilgisini birlikte yükle (Lazy loading sorununu çözer)
        List<Oyuncu> tumOyuncular = oyuncuRepository.araListe(pozisyon, takimId);
        
        // Arama filtresi varsa uygula
        String aramaDegeri = (arama == null || arama.isBlank()) ? null : arama;
        if (aramaDegeri != null) {
            String aramaLower = aramaDegeri.toLowerCase();
            tumOyuncular = tumOyuncular.stream()
                    .filter(o -> 
                        (o.getAd() != null && o.getAd().toLowerCase().contains(aramaLower)) ||
                        (o.getMilliyet() != null && o.getMilliyet().toLowerCase().contains(aramaLower))
                    )
                    .collect(java.util.stream.Collectors.toList());
        }
        
        // Sayfalama
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), tumOyuncular.size());
        List<Oyuncu> sayfalanmis = start < tumOyuncular.size() ? tumOyuncular.subList(start, end) : new java.util.ArrayList<>();
        
        return new org.springframework.data.domain.PageImpl<>(
                sayfalanmis, 
                pageable, 
                tumOyuncular.size()
        );
    }

    @Transactional(readOnly = true)
    public Oyuncu getir(Long id) {
        return oyuncuRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Oyuncu bulunamadı"));
    }

    public Oyuncu olustur(Oyuncu oyuncu) {
        if (oyuncu.getTakim() == null || oyuncu.getTakim().getId() == null || !takimRepository.existsById(oyuncu.getTakim().getId())) {
            throw new NoSuchElementException("Takım bulunamadı");
        }
        return oyuncuRepository.save(oyuncu);
    }

    public Oyuncu guncelle(Long id, Oyuncu veri) {
        Oyuncu mevcut = getir(id);
        mevcut.setAd(veri.getAd());
        mevcut.setPozisyon(veri.getPozisyon());
        mevcut.setYas(veri.getYas());
        mevcut.setMilliyet(veri.getMilliyet());
        if (veri.getTakim() != null && veri.getTakim().getId() != null) {
            mevcut.setTakim(takimRepository.findById(veri.getTakim().getId()).orElseThrow(() -> new NoSuchElementException("Takım bulunamadı")));
        }
        mevcut.setFormaNumarasi(veri.getFormaNumarasi());
        mevcut.setGoller(veri.getGoller());
        mevcut.setAsistler(veri.getAsistler());
        mevcut.setMaclar(veri.getMaclar());
        mevcut.setSariKartlar(veri.getSariKartlar());
        mevcut.setKirmiziKartlar(veri.getKirmiziKartlar());
        mevcut.setGorsel(veri.getGorsel());
        mevcut.setAktif(veri.getAktif());
        return oyuncuRepository.save(mevcut);
    }

    public void sil(Long id) {
        oyuncuRepository.delete(getir(id));
    }

    public void apiFootballdanOyunculariCek(Long takimId, int season) {
        if (!apiFootballService.isEnabled()) {
            logger.warn("API-Football devre dışı, oyuncular çekilemedi");
            return;
        }

        Takim takim = takimRepository.findById(takimId)
                .orElseThrow(() -> new NoSuchElementException("Takım bulunamadı"));

        List<ApiPlayer> apiPlayers = apiFootballService.getPlayersByTeam(takimId.intValue(), season);
        logger.info("API-Football'dan {} oyuncu çekildi (takım: {})", apiPlayers.size(), takim.getAd());
        
        final int[] kaydedilen = {0};
        final int[] guncellenen = {0};
        
        for (ApiPlayer apiPlayer : apiPlayers) {
            try {
                if (apiPlayer.getPlayer() == null || apiPlayer.getPlayer().getName() == null || apiPlayer.getPlayer().getName().isBlank()) {
                    logger.warn("Oyuncu bilgisi eksik, atlanıyor");
                    continue;
                }
                
                String oyuncuAdi = apiPlayer.getPlayer().getName();
                Integer apiId = apiPlayer.getPlayer().getId();
                Oyuncu oyuncu = apiFootballService.convertToOyuncu(apiPlayer, takim);
                
                // Önce API ID ile kontrol et, yoksa isimle kontrol et
                Oyuncu mevcutOyuncu = null;
                if (apiId != null && apiId > 0) {
                    mevcutOyuncu = oyuncuRepository.findByApiId(apiId).orElse(null);
                }
                if (mevcutOyuncu == null) {
                    mevcutOyuncu = oyuncuRepository.findByAdAndTakimId(oyuncuAdi, takimId).orElse(null);
                }
                
                if (mevcutOyuncu != null) {
                    // Mevcut oyuncuyu güncelle
                    mevcutOyuncu.setAd(oyuncu.getAd());
                    mevcutOyuncu.setYas(oyuncu.getYas());
                    mevcutOyuncu.setMilliyet(oyuncu.getMilliyet());
                    mevcutOyuncu.setGorsel(oyuncu.getGorsel());
                    mevcutOyuncu.setPozisyon(oyuncu.getPozisyon()); // Pozisyon güncelleniyor
                    mevcutOyuncu.setMaclar(oyuncu.getMaclar());
                    mevcutOyuncu.setGoller(oyuncu.getGoller());
                    mevcutOyuncu.setAsistler(oyuncu.getAsistler());
                    mevcutOyuncu.setSariKartlar(oyuncu.getSariKartlar());
                    mevcutOyuncu.setKirmiziKartlar(oyuncu.getKirmiziKartlar());
                    if (apiId != null && apiId > 0) {
                        mevcutOyuncu.setApiId(apiId);
                    }
                    oyuncuRepository.save(mevcutOyuncu);
                    guncellenen[0]++;
                    logger.debug("Oyuncu güncellendi: {} ({}) - Pozisyon: {}", oyuncuAdi, takim.getAd(), oyuncu.getPozisyon());
                } else {
                    // Yeni oyuncu kaydet
                    oyuncuRepository.save(oyuncu);
                    kaydedilen[0]++;
                    logger.info("Yeni oyuncu kaydedildi: {} ({}) - Pozisyon: {}", oyuncuAdi, takim.getAd(), oyuncu.getPozisyon());
                }
            } catch (Exception e) {
                logger.error("Oyuncu kaydedilirken hata: {} - {}", 
                    apiPlayer.getPlayer() != null ? apiPlayer.getPlayer().getName() : "Bilinmeyen", 
                    e.getMessage(), e);
            }
        }
        
        logger.info("Oyuncu çekme işlemi tamamlandı: {} yeni, {} güncellendi (takım: {})", 
            kaydedilen[0], guncellenen[0], takim.getAd());
    }
}


