package com.footbase.factory;

import com.footbase.entity.Mac;
import com.footbase.entity.Mac.Durum;
import com.footbase.entity.Takim;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class MacFactory {

    public Mac yeniMacOlustur(Takim evSahibiTakim, Takim deplasmanTakimi, OffsetDateTime tarih,
                              String mekan, String lig, String sezon, String hakemAdi, String hakemMilliyeti) {
        Mac mac = new Mac();
        mac.setEvSahibiTakim(evSahibiTakim);
        mac.setDeplasmanTakimi(deplasmanTakimi);
        mac.setTarih(tarih);
        mac.setMekan(mekan);
        mac.setLig(lig);
        mac.setSezon(sezon);
        mac.setHakemAdi(hakemAdi);
        mac.setHakemMilliyeti(hakemMilliyeti);
        mac.setDurum(Durum.PLANLANAN);
        mac.setSkorEv(0);
        mac.setSkorDep(0);
        return mac;
    }

    public Mac testMacOlustur(Takim evSahibiTakim, Takim deplasmanTakimi, String lig) {
        return yeniMacOlustur(evSahibiTakim, deplasmanTakimi, 
                             OffsetDateTime.now().plusDays(7),
                             evSahibiTakim.getStadyumAdi(), lig, "2024-2025",
                             "Test Hakem", "Türkiye");
    }

    public Mac defaultMacOlustur(Takim evSahibiTakim, Takim deplasmanTakimi) {
        return yeniMacOlustur(evSahibiTakim, deplasmanTakimi,
                             OffsetDateTime.now().plusDays(1),
                             evSahibiTakim.getStadyumAdi(), "Süper Lig", "2024-2025",
                             "Yeni Hakem", "Türkiye");
    }

    public Mac bitmisMacOlustur(Takim evSahibiTakim, Takim deplasmanTakimi, Integer skorEv, Integer skorDep,
                                String lig, String sezon, Integer seyirci) {
        Mac mac = yeniMacOlustur(evSahibiTakim, deplasmanTakimi,
                                OffsetDateTime.now().minusDays(1),
                                evSahibiTakim.getStadyumAdi(), lig, sezon,
                                "Maç Hakemi", "Türkiye");
        mac.setDurum(Durum.BITTI);
        mac.setSkorEv(skorEv);
        mac.setSkorDep(skorDep);
        mac.setSeyirci(seyirci);
        return mac;
    }
}

