package com.footbase.repository;

import com.footbase.entity.Takim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TakimRepository extends JpaRepository<Takim, Long> {
    boolean existsByAdIgnoreCase(String ad);
}


