package com.footbase.service;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Oyuncu.Pozisyon;
import com.footbase.repository.OyuncuRepository;
import com.footbase.repository.TakimRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@Transactional
public class OyuncuServisi {
    private final OyuncuRepository oyuncuRepository;
    private final TakimRepository takimRepository;

    public OyuncuServisi(OyuncuRepository oyuncuRepository, TakimRepository takimRepository) {
        this.oyuncuRepository = oyuncuRepository;
        this.takimRepository = takimRepository;
    }

    @Transactional(readOnly = true)
    public Page<Oyuncu> listele(Pozisyon pozisyon, Long takimId, String arama, Pageable pageable) {
        return oyuncuRepository.ara(pozisyon, takimId, (arama == null || arama.isBlank()) ? null : arama, pageable);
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
}


