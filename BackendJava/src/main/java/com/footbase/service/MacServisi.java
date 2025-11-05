package com.footbase.service;

import com.footbase.entity.Mac;
import com.footbase.repository.MacRepository;
import com.footbase.repository.TakimRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@Transactional
public class MacServisi {
    private final MacRepository macRepository;
    private final TakimRepository takimRepository;

    public MacServisi(MacRepository macRepository, TakimRepository takimRepository) {
        this.macRepository = macRepository;
        this.takimRepository = takimRepository;
    }

    @Transactional(readOnly = true)
    public Page<Mac> listele(Pageable pageable) { return macRepository.findAll(pageable); }

    @Transactional(readOnly = true)
    public Mac getir(Long id) { return macRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Maç bulunamadı")); }

    public Mac olustur(Mac mac) {
        if (mac.getEvSahibiTakim() == null || mac.getEvSahibiTakim().getId() == null || !takimRepository.existsById(mac.getEvSahibiTakim().getId())) {
            throw new NoSuchElementException("Ev sahibi takım bulunamadı");
        }
        if (mac.getDeplasmanTakimi() == null || mac.getDeplasmanTakimi().getId() == null || !takimRepository.existsById(mac.getDeplasmanTakimi().getId())) {
            throw new NoSuchElementException("Deplasman takımı bulunamadı");
        }
        return macRepository.save(mac);
    }

    public Mac guncelle(Long id, Mac veri) {
        Mac mevcut = getir(id);
        if (veri.getEvSahibiTakim() != null && veri.getEvSahibiTakim().getId() != null) {
            mevcut.setEvSahibiTakim(takimRepository.findById(veri.getEvSahibiTakim().getId()).orElseThrow(() -> new NoSuchElementException("Ev sahibi takım bulunamadı")));
        }
        if (veri.getDeplasmanTakimi() != null && veri.getDeplasmanTakimi().getId() != null) {
            mevcut.setDeplasmanTakimi(takimRepository.findById(veri.getDeplasmanTakimi().getId()).orElseThrow(() -> new NoSuchElementException("Deplasman takımı bulunamadı")));
        }
        mevcut.setTarih(veri.getTarih());
        mevcut.setMekan(veri.getMekan());
        mevcut.setLig(veri.getLig());
        mevcut.setSezon(veri.getSezon());
        mevcut.setDurum(veri.getDurum());
        mevcut.setSkorEv(veri.getSkorEv());
        mevcut.setSkorDep(veri.getSkorDep());
        mevcut.setSeyirci(veri.getSeyirci());
        mevcut.setHakemAdi(veri.getHakemAdi());
        mevcut.setHakemMilliyeti(veri.getHakemMilliyeti());
        return macRepository.save(mevcut);
    }

    public void sil(Long id) { macRepository.delete(getir(id)); }
}


