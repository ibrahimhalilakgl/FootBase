package com.footbase.repository;

import com.footbase.entity.Oyuncu;
import com.footbase.entity.Oyuncu.Pozisyon;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OyuncuRepository extends JpaRepository<Oyuncu, Long> {

    @Query("SELECT o FROM Oyuncu o LEFT JOIN FETCH o.takim " +
            "WHERE (:pozisyon IS NULL OR o.pozisyon = :pozisyon) " +
            "AND (:takimId IS NULL OR o.takim.id = :takimId)")
    java.util.List<Oyuncu> araListe(
            @Param("pozisyon") Pozisyon pozisyon,
            @Param("takimId") Long takimId
    );
    
    @Query("SELECT o FROM Oyuncu o " +
            "WHERE (:pozisyon IS NULL OR o.pozisyon = :pozisyon) " +
            "AND (:takimId IS NULL OR o.takim.id = :takimId)")
    Page<Oyuncu> ara(
            @Param("pozisyon") Pozisyon pozisyon,
            @Param("takimId") Long takimId,
            Pageable pageable
    );

    java.util.List<Oyuncu> findByTakimId(Long takimId);
    
    java.util.Optional<Oyuncu> findByAdAndTakimId(String ad, Long takimId);
    
    java.util.Optional<Oyuncu> findByApiId(Integer apiId);
}


