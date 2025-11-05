package com.footbase.service;

import com.footbase.entity.Takim;
import com.footbase.repository.TakimRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@Transactional
public class TakimServisi {
    private final TakimRepository takimRepository;

    public TakimServisi(TakimRepository takimRepository) {
        this.takimRepository = takimRepository;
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
}


