package com.footbase.service;

import com.footbase.api.dto.ApiTeam;
import com.footbase.api.service.ApiFootballService;
import com.footbase.entity.Oyuncu;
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
public class TakimServisi {
    private static final Logger logger = LoggerFactory.getLogger(TakimServisi.class);
    private final TakimRepository takimRepository;
    private final OyuncuRepository oyuncuRepository;
    private final ApiFootballService apiFootballService;

    public TakimServisi(TakimRepository takimRepository, OyuncuRepository oyuncuRepository, ApiFootballService apiFootballService) {
        this.takimRepository = takimRepository;
        this.oyuncuRepository = oyuncuRepository;
        this.apiFootballService = apiFootballService;
    }

    @Transactional(readOnly = true)
    public Page<Takim> listele(Pageable pageable) { return takimRepository.findAll(pageable); }

    @Transactional(readOnly = true)
    public Takim getir(Long id) { return takimRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Takım bulunamadı")); }

    public Takim olustur(Takim takim) { return takimRepository.save(takim); }

    public Takim guncelle(Long id, Takim veri) {
        Takim mevcut = getir(id);
        mevcut.setAd(veri.getAd());
        mevcut.setSehir(veri.getSehir());
        mevcut.setUlke(veri.getUlke());
        mevcut.setKurulusYili(veri.getKurulusYili());
        mevcut.setStadyumAdi(veri.getStadyumAdi());
        mevcut.setStadyumKapasitesi(veri.getStadyumKapasitesi());
        mevcut.setRenkBirincil(veri.getRenkBirincil());
        mevcut.setRenkIkincil(veri.getRenkIkincil());
        mevcut.setTeknikDirektorAdi(veri.getTeknikDirektorAdi());
        mevcut.setTeknikDirektorMilliyeti(veri.getTeknikDirektorMilliyeti());
        mevcut.setLig(veri.getLig());
        mevcut.setLogo(veri.getLogo());
        mevcut.setAktif(veri.getAktif());
        return takimRepository.save(mevcut);
    }

    public void sil(Long id) { takimRepository.delete(getir(id)); }

    @Transactional(readOnly = true)
    public List<Oyuncu> takiminOyunculariniGetir(Long takimId) {
        getir(takimId);
        return oyuncuRepository.findByTakimId(takimId);
    }

    public void apiFootballdanTakimlariCek(int leagueId, int season) {
        if (!apiFootballService.isEnabled()) {
            logger.warn("API-Football devre dışı, takımlar çekilemedi");
            return;
        }

        // Lig ismini belirle
        String ligAdi = getLigAdi(leagueId);
        
        List<ApiTeam> apiTeams = apiFootballService.getTeamsByLeague(leagueId, season);
        logger.info("API-Football'dan {} takım çekildi", apiTeams.size());
        
        for (ApiTeam apiTeam : apiTeams) {
            try {
                if (apiTeam.getTeam() == null || apiTeam.getTeam().getName() == null) {
                    logger.warn("Takım bilgisi eksik, atlanıyor");
                    continue;
                }
                
                Takim takim = apiFootballService.convertToTakim(apiTeam);
                takim.setLig(ligAdi);
                
                // Önce API ID ile kontrol et, yoksa isimle kontrol et
                Takim mevcutTakim = null;
                if (takim.getApiId() != null) {
                    mevcutTakim = takimRepository.findByApiId(takim.getApiId()).orElse(null);
                }
                if (mevcutTakim == null) {
                    mevcutTakim = takimRepository.findByAd(takim.getAd()).orElse(null);
                }
                
                if (mevcutTakim != null) {
                    // Mevcut takımı güncelle
                    mevcutTakim.setAd(takim.getAd());
                    mevcutTakim.setUlke(takim.getUlke());
                    mevcutTakim.setKurulusYili(takim.getKurulusYili());
                    mevcutTakim.setStadyumAdi(takim.getStadyumAdi());
                    mevcutTakim.setStadyumKapasitesi(takim.getStadyumKapasitesi());
                    mevcutTakim.setLogo(takim.getLogo());
                    mevcutTakim.setLig(ligAdi);
                    if (takim.getApiId() != null) {
                        mevcutTakim.setApiId(takim.getApiId());
                    }
                    takimRepository.save(mevcutTakim);
                    logger.debug("Takım güncellendi: {}", mevcutTakim.getAd());
                } else {
                    // Yeni takım kaydet
                    takimRepository.save(takim);
                    logger.info("Yeni takım kaydedildi: {}", takim.getAd());
                }
            } catch (Exception e) {
                logger.error("Takım kaydedilirken hata: {} - {}", apiTeam.getTeam() != null ? apiTeam.getTeam().getName() : "Bilinmeyen", e.getMessage(), e);
            }
        }
        logger.info("Takım çekme işlemi tamamlandı");
    }
    
    private String getLigAdi(int leagueId) {
        return switch (leagueId) {
            case 203 -> "Süper Lig";
            case 39 -> "Premier League";
            case 140 -> "La Liga";
            case 78 -> "Bundesliga";
            case 135 -> "Serie A";
            case 61 -> "Ligue 1";
            default -> "Lig " + leagueId;
        };
    }
}




