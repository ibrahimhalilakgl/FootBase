package com.footbase.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.time.LocalDate;

@Entity
@Table(name = "transferler", indexes = {
        @Index(name = "idx_transfer_oyuncu", columnList = "oyuncu_id"),
        @Index(name = "idx_transfer_tarih", columnList = "tarih")
})
public class Transfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "oyuncu_id", nullable = false)
    private Oyuncu oyuncu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eski_takim_id")
    private Takim eskiTakim;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "yeni_takim_id")
    private Takim yeniTakim;

    @Column(nullable = false)
    private LocalDate tarih;

    @NotBlank
    @Column(nullable = false)
    private String tip; // Transfer, Loan, Free, etc.

    @CreationTimestamp
    @Column(name = "olusturulma_zamani", nullable = false, updatable = false)
    private OffsetDateTime olusturulmaZamani;

    @UpdateTimestamp
    @Column(name = "guncellenme_zamani", nullable = false)
    private OffsetDateTime guncellenmeZamani;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Oyuncu getOyuncu() { return oyuncu; }
    public void setOyuncu(Oyuncu oyuncu) { this.oyuncu = oyuncu; }
    public Takim getEskiTakim() { return eskiTakim; }
    public void setEskiTakim(Takim eskiTakim) { this.eskiTakim = eskiTakim; }
    public Takim getYeniTakim() { return yeniTakim; }
    public void setYeniTakim(Takim yeniTakim) { this.yeniTakim = yeniTakim; }
    public LocalDate getTarih() { return tarih; }
    public void setTarih(LocalDate tarih) { this.tarih = tarih; }
    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }
    public OffsetDateTime getOlusturulmaZamani() { return olusturulmaZamani; }
    public OffsetDateTime getGuncellenmeZamani() { return guncellenmeZamani; }
}

