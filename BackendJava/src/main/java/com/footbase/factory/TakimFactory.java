package com.footbase.factory;

import com.footbase.entity.Takim;
import org.springframework.stereotype.Component;

@Component
public class TakimFactory {

    public Takim yeniTakimOlustur(String ad, String sehir, String ulke, Integer kurulusYili, 
                                   String stadyumAdi, Integer stadyumKapasitesi,
                                   String renkBirincil, String renkIkincil,
                                   String teknikDirektorAdi, String teknikDirektorMilliyeti, String lig) {
        Takim takim = new Takim();
        takim.setAd(ad);
        takim.setSehir(sehir);
        takim.setUlke(ulke);
        takim.setKurulusYili(kurulusYili);
        takim.setStadyumAdi(stadyumAdi);
        takim.setStadyumKapasitesi(stadyumKapasitesi);
        takim.setRenkBirincil(renkBirincil);
        takim.setRenkIkincil(renkIkincil);
        takim.setTeknikDirektorAdi(teknikDirektorAdi);
        takim.setTeknikDirektorMilliyeti(teknikDirektorMilliyeti);
        takim.setLig(lig);
        takim.setAktif(true);
        return takim;
    }

    public Takim testTakimOlustur(String ad, String lig) {
        return yeniTakimOlustur(ad, "İstanbul", "Türkiye", 1900, 
                               "Test Stadyumu", 10000, 
                               "Kırmızı", "Beyaz", 
                               "Test Teknik Direktör", "Türkiye", lig);
    }

    public Takim defaultTakimOlustur(String ad) {
        return yeniTakimOlustur(ad, "Ankara", "Türkiye", 2000,
                               "Yeni Stadyum", 20000,
                               "Mavi", "Beyaz",
                               "Yeni Teknik Direktör", "Türkiye", "Süper Lig");
    }

    public Takim buyukKulupOlustur(String ad, String sehir, String ulke, Integer kurulusYili,
                                   String stadyumAdi, Integer stadyumKapasitesi, String lig) {
        return yeniTakimOlustur(ad, sehir, ulke, kurulusYili,
                               stadyumAdi, stadyumKapasitesi,
                               "Beyaz", "Siyah",
                               "Ünlü Teknik Direktör", ulke, lig);
    }
}

