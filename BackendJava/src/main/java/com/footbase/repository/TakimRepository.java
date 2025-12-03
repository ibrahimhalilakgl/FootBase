package com.footbase.repository;

import com.footbase.entity.Takim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TakimRepository extends JpaRepository<Takim, Long> {
    boolean existsByAdIgnoreCase(String ad);
    Optional<Takim> findByAd(String ad);
    Optional<Takim> findByApiId(Integer apiId);
}


