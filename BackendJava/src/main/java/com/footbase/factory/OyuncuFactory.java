package com.footbase.factory;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Oyuncu.Pozisyon;
import com.footbase.entity.Takim;
import org.springframework.stereotype.Component;

@Component
public class OyuncuFactory {

    public Oyuncu yeniOyuncuOlustur(String ad, Pozisyon pozisyon, Integer yas, String milliyet, Takim takim, Integer formaNumarasi) {
        Oyuncu oyuncu = new Oyuncu();
        oyuncu.setAd(ad);
        oyuncu.setPozisyon(pozisyon);
        oyuncu.setYas(yas);
        oyuncu.setMilliyet(milliyet);
        oyuncu.setTakim(takim);
        oyuncu.setFormaNumarasi(formaNumarasi);
        oyuncu.setGoller(0);
        oyuncu.setAsistler(0);
        oyuncu.setMaclar(0);
        oyuncu.setSariKartlar(0);
        oyuncu.setKirmiziKartlar(0);
        oyuncu.setAktif(true);
        return oyuncu;
    }

    public Oyuncu testOyuncuOlustur(String ad, Pozisyon pozisyon, Takim takim) {
        return yeniOyuncuOlustur(ad, pozisyon, 25, "Türkiye", takim, 10);
    }

    public Oyuncu defaultOyuncuOlustur(Takim takim) {
        return yeniOyuncuOlustur("Yeni Oyuncu", Pozisyon.ORTA_SAHA, 22, "Türkiye", takim, 99);
    }

    public Oyuncu unluOyuncuOlustur(String ad, Pozisyon pozisyon, String milliyet, Takim takim, Integer formaNumarasi, Integer goller, Integer asistler) {
        Oyuncu oyuncu = yeniOyuncuOlustur(ad, pozisyon, 28, milliyet, takim, formaNumarasi);
        oyuncu.setGoller(goller);
        oyuncu.setAsistler(asistler);
        oyuncu.setMaclar(50);
        return oyuncu;
    }
}

