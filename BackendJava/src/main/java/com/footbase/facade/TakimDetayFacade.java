package com.footbase.facade;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Takim;
import com.footbase.service.TakimServisi;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class TakimDetayFacade {
    private final TakimServisi takimServisi;

    public TakimDetayFacade(TakimServisi takimServisi) {
        this.takimServisi = takimServisi;
    }

    public Map<String, Object> takimDetayiniGetir(Long takimId) {
        Takim takim = takimServisi.getir(takimId);
        List<Oyuncu> oyuncular = takimServisi.takiminOyunculariniGetir(takimId);
        Map<String, Object> istatistikler = istatistikleriHesapla(oyuncular);
        Map<String, Object> detay = new HashMap<>();
        detay.put("takim", takim);
        detay.put("oyuncular", oyuncular);
        detay.put("oyuncuSayisi", oyuncular.size());
        detay.put("istatistikler", istatistikler);
        
        return detay;
    }

    private Map<String, Object> istatistikleriHesapla(List<Oyuncu> oyuncular) {
        Map<String, Object> istatistikler = new HashMap<>();
        
        int toplamGol = oyuncular.stream().mapToInt(Oyuncu::getGoller).sum();
        int toplamAsist = oyuncular.stream().mapToInt(Oyuncu::getAsistler).sum();
        int toplamMac = oyuncular.stream().mapToInt(Oyuncu::getMaclar).sum();
        int toplamSariKart = oyuncular.stream().mapToInt(Oyuncu::getSariKartlar).sum();
        int toplamKirmiziKart = oyuncular.stream().mapToInt(Oyuncu::getKirmiziKartlar).sum();
        
        long kaleciSayisi = oyuncular.stream().filter(o -> o.getPozisyon().name().equals("KALECI")).count();
        long defansSayisi = oyuncular.stream().filter(o -> o.getPozisyon().name().equals("DEFANS")).count();
        long ortaSahaSayisi = oyuncular.stream().filter(o -> o.getPozisyon().name().equals("ORTA_SAHA")).count();
        long forvetSayisi = oyuncular.stream().filter(o -> o.getPozisyon().name().equals("FORVET")).count();
        
        istatistikler.put("toplamGol", toplamGol);
        istatistikler.put("toplamAsist", toplamAsist);
        istatistikler.put("toplamMac", toplamMac);
        istatistikler.put("toplamSariKart", toplamSariKart);
        istatistikler.put("toplamKirmiziKart", toplamKirmiziKart);
        istatistikler.put("kaleciSayisi", kaleciSayisi);
        istatistikler.put("defansSayisi", defansSayisi);
        istatistikler.put("ortaSahaSayisi", ortaSahaSayisi);
        istatistikler.put("forvetSayisi", forvetSayisi);
        
        return istatistikler;
    }
}

