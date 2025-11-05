package com.footbase.controller;

import com.footbase.entity.Takim;
import com.footbase.service.TakimServisi;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/teams", "/api/takimlar"})
public class TakimController {
    private final TakimServisi takimServisi;

    public TakimController(TakimServisi takimServisi) {
        this.takimServisi = takimServisi;
    }

    @GetMapping
    public ResponseEntity<Page<Takim>> listele(@RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(takimServisi.listele(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Takim> getir(@PathVariable Long id) { return ResponseEntity.ok(takimServisi.getir(id)); }

    @PostMapping
    public ResponseEntity<Takim> olustur(@Valid @RequestBody Takim takim) { return ResponseEntity.ok(takimServisi.olustur(takim)); }

    @PutMapping("/{id}")
    public ResponseEntity<Takim> guncelle(@PathVariable Long id, @Valid @RequestBody Takim takim) { return ResponseEntity.ok(takimServisi.guncelle(id, takim)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) { takimServisi.sil(id); return ResponseEntity.noContent().build(); }
}


