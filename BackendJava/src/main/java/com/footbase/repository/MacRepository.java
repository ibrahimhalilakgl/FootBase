package com.footbase.repository;

import com.footbase.entity.Mac;
import com.footbase.entity.Takim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.Optional;

public interface MacRepository extends JpaRepository<Mac, Long> {
    Optional<Mac> findByEvSahibiTakimAndDeplasmanTakimiAndTarih(Takim evSahibiTakim, Takim deplasmanTakimi, OffsetDateTime tarih);
}


