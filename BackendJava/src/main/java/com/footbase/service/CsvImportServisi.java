package com.footbase.service;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Oyuncu.Pozisyon;
import com.footbase.entity.Takim;
import com.footbase.repository.OyuncuRepository;
import com.footbase.repository.TakimRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class CsvImportServisi {
    private static final Logger logger = LoggerFactory.getLogger(CsvImportServisi.class);
    private final OyuncuRepository oyuncuRepository;
    private final TakimRepository takimRepository;

    public CsvImportServisi(OyuncuRepository oyuncuRepository, TakimRepository takimRepository) {
        this.oyuncuRepository = oyuncuRepository;
        this.takimRepository = takimRepository;
    }

    public Map<String, Object> csvdenOyunculariYukle(String dosyaYolu) {
        Map<String, Object> sonuc = new HashMap<>();
        int kaydedilen = 0;
        int guncellenen = 0;
        int hatali = 0;
        List<String> hatalar = new ArrayList<>();

        try {
            Path path = Paths.get(dosyaYolu);
            if (!Files.exists(path)) {
                sonuc.put("basari", false);
                sonuc.put("mesaj", "Dosya bulunamadı: " + dosyaYolu);
                return sonuc;
            }

            logger.info("CSV dosyası okunuyor: {}", dosyaYolu);
            
            try (BufferedReader br = new BufferedReader(new FileReader(dosyaYolu))) {
                String satir;
                boolean ilkSatir = true;
                
                while ((satir = br.readLine()) != null) {
                    if (ilkSatir) {
                        ilkSatir = false;
                        continue; // Header satırını atla
                    }
                    
                    if (satir.trim().isEmpty()) {
                        continue;
                    }
                    
                    try {
                        String[] degerler = satir.split(";");
                        
                        if (degerler.length < 20) {
                            hatali++;
                            continue;
                        }
                        
                        // CSV kolonlarını parse et
                        String oyuncuAdi = getValue(degerler, 1); // Name
                        String firstName = getValue(degerler, 2); // Firstname
                        String lastName = getValue(degerler, 3); // Lastname
                        String ageStr = getValue(degerler, 4); // Age
                        String nationality = getValue(degerler, 8); // Nationality
                        String photo = getValue(degerler, 12); // Photo
                        String teamName = getValue(degerler, 14); // Team name
                        String teamIdStr = getValue(degerler, 13); // Team id
                        String position = getValue(degerler, 26); // Games position
                        String appearancesStr = getValue(degerler, 22); // Games appearences
                        String goalsStr = getValue(degerler, 35); // Goals total
                        String assistsStr = getValue(degerler, 37); // Goals assists
                        String yellowCardsStr = getValue(degerler, 51); // Cards yellow
                        String redCardsStr = getValue(degerler, 53); // Cards red
                        
                        // Takımı bul veya oluştur
                        Takim takim = takimRepository.findByAd(teamName)
                                .orElseGet(() -> {
                                    Takim yeniTakim = new Takim();
                                    yeniTakim.setAd(teamName);
                                    yeniTakim.setSehir("Bilinmiyor");
                                    yeniTakim.setUlke("Bilinmiyor");
                                    yeniTakim.setKurulusYili(1900);
                                    yeniTakim.setStadyumAdi("Bilinmeyen Stadyum");
                                    yeniTakim.setStadyumKapasitesi(10000);
                                    yeniTakim.setRenkBirincil("#000000");
                                    yeniTakim.setRenkIkincil("#FFFFFF");
                                    yeniTakim.setTeknikDirektorAdi("Bilinmiyor");
                                    yeniTakim.setTeknikDirektorMilliyeti("Bilinmiyor");
                                    yeniTakim.setLig("Bilinmeyen Lig");
                                    yeniTakim.setAktif(true);
                                    return takimRepository.save(yeniTakim);
                                });
                        
                        // Oyuncu adını oluştur
                        String tamAdTemp = oyuncuAdi;
                        if (tamAdTemp == null || tamAdTemp.isEmpty()) {
                            tamAdTemp = (firstName != null ? firstName : "") + " " + (lastName != null ? lastName : "");
                            tamAdTemp = tamAdTemp.trim();
                        }
                        
                        if (tamAdTemp.isEmpty()) {
                            hatali++;
                            continue;
                        }
                        
                        final String tamAd = tamAdTemp;
                        
                        // Değerleri parse et
                        final Integer yas = parseInteger(ageStr, 25);
                        final Integer maclar = parseInteger(appearancesStr, 0);
                        final Integer goller = parseInteger(goalsStr, 0);
                        final Integer asistler = parseInteger(assistsStr, 0);
                        final Integer sariKartlar = parseInteger(yellowCardsStr, 0);
                        final Integer kirmiziKartlar = parseInteger(redCardsStr, 0);
                        final Pozisyon pozisyon = mapPosition(position);
                        final String finalNationality = nationality != null && !nationality.isEmpty() ? nationality : "Bilinmiyor";
                        final String finalPhoto = photo;
                        
                        // Oyuncuyu bul veya oluştur
                        final int[] guncellenenArr = {guncellenen};
                        final int[] kaydedilenArr = {kaydedilen};
                        
                        oyuncuRepository.findByAdAndTakimId(tamAd, takim.getId())
                                .ifPresentOrElse(
                                        mevcutOyuncu -> {
                                            // Mevcut oyuncuyu güncelle
                                            mevcutOyuncu.setYas(yas);
                                            mevcutOyuncu.setMilliyet(finalNationality);
                                            mevcutOyuncu.setGorsel(finalPhoto);
                                            mevcutOyuncu.setPozisyon(pozisyon);
                                            mevcutOyuncu.setMaclar(maclar);
                                            mevcutOyuncu.setGoller(goller);
                                            mevcutOyuncu.setAsistler(asistler);
                                            mevcutOyuncu.setSariKartlar(sariKartlar);
                                            mevcutOyuncu.setKirmiziKartlar(kirmiziKartlar);
                                            oyuncuRepository.save(mevcutOyuncu);
                                            guncellenenArr[0]++;
                                        },
                                        () -> {
                                            // Yeni oyuncu oluştur
                                            Oyuncu oyuncu = new Oyuncu();
                                            oyuncu.setAd(tamAd);
                                            oyuncu.setYas(yas);
                                            oyuncu.setMilliyet(finalNationality);
                                            oyuncu.setGorsel(finalPhoto);
                                            oyuncu.setTakim(takim);
                                            oyuncu.setPozisyon(pozisyon);
                                            oyuncu.setFormaNumarasi(99);
                                            oyuncu.setMaclar(maclar);
                                            oyuncu.setGoller(goller);
                                            oyuncu.setAsistler(asistler);
                                            oyuncu.setSariKartlar(sariKartlar);
                                            oyuncu.setKirmiziKartlar(kirmiziKartlar);
                                            oyuncu.setAktif(true);
                                            oyuncuRepository.save(oyuncu);
                                            kaydedilenArr[0]++;
                                        }
                                );
                        
                        guncellenen = guncellenenArr[0];
                        kaydedilen = kaydedilenArr[0];
                    } catch (Exception e) {
                        hatali++;
                        logger.error("Satır işlenirken hata: {}", e.getMessage());
                        hatalar.add("Satır hatası: " + e.getMessage());
                    }
                }
            }
            
            sonuc.put("basari", true);
            sonuc.put("mesaj", "CSV dosyası başarıyla yüklendi");
            sonuc.put("kaydedilen", kaydedilen);
            sonuc.put("guncellenen", guncellenen);
            sonuc.put("hatali", hatali);
            sonuc.put("toplam", kaydedilen + guncellenen);
            
            logger.info("CSV yükleme tamamlandı: {} yeni, {} güncellendi, {} hatalı", kaydedilen, guncellenen, hatali);
            
        } catch (IOException e) {
            logger.error("CSV dosyası okunurken hata", e);
            sonuc.put("basari", false);
            sonuc.put("mesaj", "Dosya okuma hatası: " + e.getMessage());
        } catch (Exception e) {
            logger.error("CSV yükleme hatası", e);
            sonuc.put("basari", false);
            sonuc.put("mesaj", "Yükleme hatası: " + e.getMessage());
        }
        
        return sonuc;
    }
    
    private String getValue(String[] array, int index) {
        if (index < array.length && array[index] != null) {
            return array[index].trim();
        }
        return "";
    }
    
    private Integer parseInteger(String value, int defaultValue) {
        if (value == null || value.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    private Pozisyon mapPosition(String position) {
        if (position == null || position.isEmpty()) {
            return Pozisyon.ORTA_SAHA;
        }
        String pos = position.toUpperCase();
        if (pos.contains("GOALKEEPER") || pos.contains("GK") || pos.contains("G")) {
            return Pozisyon.KALECI;
        } else if (pos.contains("DEFENDER") || pos.contains("DEF") || pos.contains("D")) {
            return Pozisyon.DEFANS;
        } else if (pos.contains("MIDFIELDER") || pos.contains("MID") || pos.contains("M")) {
            return Pozisyon.ORTA_SAHA;
        } else if (pos.contains("ATTACKER") || pos.contains("ATT") || pos.contains("FORWARD") || pos.contains("F")) {
            return Pozisyon.FORVET;
        }
        return Pozisyon.ORTA_SAHA;
    }
}

