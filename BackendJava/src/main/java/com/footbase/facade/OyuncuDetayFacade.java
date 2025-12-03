package com.footbase.facade;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Takim;
import com.footbase.service.OyuncuServisi;
import com.footbase.service.TakimServisi;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class OyuncuDetayFacade {
    private final OyuncuServisi oyuncuServisi;
    private final TakimServisi takimServisi;

    public OyuncuDetayFacade(OyuncuServisi oyuncuServisi, TakimServisi takimServisi) {
        this.oyuncuServisi = oyuncuServisi;
        this.takimServisi = takimServisi;
    }

    public Map<String, Object> oyuncuDetayiniGetir(Long oyuncuId) {
        Oyuncu oyuncu = oyuncuServisi.getir(oyuncuId);
        
        Takim takim = null;
        if (oyuncu.getTakim() != null && oyuncu.getTakim().getId() != null) {
            takim = takimServisi.getir(oyuncu.getTakim().getId());
        }
        
        List<Oyuncu> benzerOyuncular = benzerOyunculariGetir(oyuncu);
        Map<String, Object> istatistikler = istatistikleriHesapla(oyuncu);
        Map<String, Object> detay = new HashMap<>();
        detay.put("oyuncu", oyuncu);
        detay.put("takim", takim);
        detay.put("benzerOyuncular", benzerOyuncular);
        detay.put("istatistikler", istatistikler);
        
        return detay;
    }

    private List<Oyuncu> benzerOyunculariGetir(Oyuncu oyuncu) {
        return List.of();
    }

    private Map<String, Object> istatistikleriHesapla(Oyuncu oyuncu) {
        Map<String, Object> istatistikler = new HashMap<>();
        
        double macBasiGol = oyuncu.getMaclar() > 0 
            ? (double) oyuncu.getGoller() / oyuncu.getMaclar() 
            : 0.0;
        
        double macBasiAsist = oyuncu.getMaclar() > 0 
            ? (double) oyuncu.getAsistler() / oyuncu.getMaclar() 
            : 0.0;
        
        int disiplinPuani = oyuncu.getSariKartlar() * 1 + oyuncu.getKirmiziKartlar() * 3;
        
        istatistikler.put("macBasiGol", Math.round(macBasiGol * 100.0) / 100.0);
        istatistikler.put("macBasiAsist", Math.round(macBasiAsist * 100.0) / 100.0);
        istatistikler.put("disiplinPuani", disiplinPuani);
        istatistikler.put("toplamKatki", oyuncu.getGoller() + oyuncu.getAsistler());
        
        return istatistikler;
    }
}

