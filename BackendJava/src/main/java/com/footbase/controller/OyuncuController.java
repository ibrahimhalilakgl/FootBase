package com.footbase.controller;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Oyuncu.Pozisyon;
import com.footbase.facade.OyuncuDetayFacade;
import com.footbase.service.OyuncuServisi;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/players", "/api/oyuncular"})
public class OyuncuController {
    private final OyuncuServisi oyuncuServisi;
    private final OyuncuDetayFacade oyuncuDetayFacade;

    public OyuncuController(OyuncuServisi oyuncuServisi, OyuncuDetayFacade oyuncuDetayFacade) {
        this.oyuncuServisi = oyuncuServisi;
        this.oyuncuDetayFacade = oyuncuDetayFacade;
    }

    @GetMapping
    public ResponseEntity<Page<Oyuncu>> listele(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false, name = "pozisyon") String pozisyonStr,
            @RequestParam(required = false, name = "position") String positionStr,
            @RequestParam(required = false, name = "takimId") Long takimId,
            @RequestParam(required = false, name = "teamId") Long teamId,
            @RequestParam(required = false, name = "arama") String arama,
            @RequestParam(required = false, name = "search") String search
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "ad"));
        String aramaDegeri = (arama != null && !arama.isBlank()) ? arama : search;
        Long takimIdDegeri = (takimId != null) ? takimId : teamId;
        String pozisyonDegeri = (pozisyonStr != null && !pozisyonStr.isBlank()) ? pozisyonStr : positionStr;
        Pozisyon pozisyon = null;
        if (pozisyonDegeri != null && !pozisyonDegeri.isBlank()) {
            String norm = pozisyonDegeri.trim().toUpperCase().replace('-', '_').replace(' ', '_');
            try { pozisyon = Pozisyon.valueOf(norm); } catch (IllegalArgumentException ignored) { pozisyon = null; }
        }
        return ResponseEntity.ok(oyuncuServisi.listele(pozisyon, takimIdDegeri, aramaDegeri, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Oyuncu> getir(@PathVariable Long id) { return ResponseEntity.ok(oyuncuServisi.getir(id)); }

    /**
     * Facade Pattern kullanarak oyuncu detayını, takım bilgisini ve istatistiklerini getirir
     */
    @GetMapping("/{id}/detay")
    public ResponseEntity<?> oyuncuDetayiniGetir(@PathVariable Long id) {
        return ResponseEntity.ok(oyuncuDetayFacade.oyuncuDetayiniGetir(id));
    }

    @PostMapping
    public ResponseEntity<Oyuncu> olustur(@Valid @RequestBody Oyuncu oyuncu) { return ResponseEntity.ok(oyuncuServisi.olustur(oyuncu)); }

    @PutMapping("/{id}")
    public ResponseEntity<Oyuncu> guncelle(@PathVariable Long id, @Valid @RequestBody Oyuncu oyuncu) { return ResponseEntity.ok(oyuncuServisi.guncelle(id, oyuncu)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) { oyuncuServisi.sil(id); return ResponseEntity.noContent().build(); }
}


