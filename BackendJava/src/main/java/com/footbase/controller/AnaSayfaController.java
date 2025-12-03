package com.footbase.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AnaSayfaController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> anaSayfa() {
        Map<String, Object> response = new HashMap<>();
        response.put("mesaj", "FootBase API - Futbol Veritabanı API");
        response.put("versiyon", "1.0.0");
        response.put("durum", "aktif");
        response.put("endpoints", Map.of(
            "oyuncular", "/api/oyuncular veya /api/players",
            "takimlar", "/api/takimlar veya /api/teams",
            "maclar", "/api/maclar veya /api/matches",
            "swagger", "/swagger-ui.html"
        ));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/health")
    public ResponseEntity<Map<String, Object>> saglik() {
        Map<String, Object> response = new HashMap<>();
        response.put("durum", "OK");
        response.put("zaman", java.time.OffsetDateTime.now().toString());
        return ResponseEntity.ok(response);
    }
}



