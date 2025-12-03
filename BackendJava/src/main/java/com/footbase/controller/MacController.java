package com.footbase.controller;

import com.footbase.entity.Mac;
import com.footbase.service.MacServisi;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/matches", "/api/maclar"})
public class MacController {
    private final MacServisi macServisi;

    public MacController(MacServisi macServisi) {
        this.macServisi = macServisi;
    }

    @GetMapping
    public ResponseEntity<Page<Mac>> listele(@RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "10") int size,
                                            @RequestParam(required = false) Integer leagueId,
                                            @RequestParam(required = false) Integer season) {
        Pageable pageable = PageRequest.of(page, size);
        
        if (leagueId != null && season != null) {
            try {
                macServisi.anlikMacGuncelle(leagueId, season);
            } catch (Exception e) {
                // Hata olsa bile maç listesini döndür
            }
        }
        
        return ResponseEntity.ok(macServisi.listele(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mac> getir(@PathVariable Long id) { return ResponseEntity.ok(macServisi.getir(id)); }

    @PostMapping
    public ResponseEntity<Mac> olustur(@Valid @RequestBody Mac mac) { return ResponseEntity.ok(macServisi.olustur(mac)); }

    @PutMapping("/{id}")
    public ResponseEntity<Mac> guncelle(@PathVariable Long id, @Valid @RequestBody Mac mac) { return ResponseEntity.ok(macServisi.guncelle(id, mac)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) { macServisi.sil(id); return ResponseEntity.noContent().build(); }
}


