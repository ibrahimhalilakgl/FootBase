package com.footbase.repository;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Oyuncu.Pozisyon;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OyuncuRepository extends JpaRepository<Oyuncu, Long> {

    @Query("SELECT o FROM Oyuncu o " +
            "WHERE (:pozisyon IS NULL OR o.pozisyon = :pozisyon) " +
            "AND (:takimId IS NULL OR o.takim.id = :takimId) " +
            "AND ((:arama) IS NULL OR LOWER(o.ad) LIKE LOWER(CONCAT('%', :arama, '%')) " +
            "     OR LOWER(o.milliyet) LIKE LOWER(CONCAT('%', :arama, '%')))" )
    Page<Oyuncu> ara(
            @Param("pozisyon") Pozisyon pozisyon,
            @Param("takimId") Long takimId,
            @Param("arama") String arama,
            Pageable pageable
    );
}


