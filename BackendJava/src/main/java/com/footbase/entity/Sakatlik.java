package com.footbase.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "sakatliklar", indexes = {
        @Index(name = "idx_sakatlik_oyuncu", columnList = "oyuncu_id"),
        @Index(name = "idx_sakatlik_takim", columnList = "takim_id")
})
public class Sakatlik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "oyuncu_id", nullable = false)
    private Oyuncu oyuncu;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "takim_id", nullable = false)
    private Takim takim;

    @NotBlank
    @Column(nullable = false)
    private String neden; // Injury reason

    @Column(name = "fixture_id")
    private Integer fixtureId;

    @Column(nullable = false)
    private Boolean aktif = true;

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
    public Takim getTakim() { return takim; }
    public void setTakim(Takim takim) { this.takim = takim; }
    public String getNeden() { return neden; }
    public void setNeden(String neden) { this.neden = neden; }
    public Integer getFixtureId() { return fixtureId; }
    public void setFixtureId(Integer fixtureId) { this.fixtureId = fixtureId; }
    public Boolean getAktif() { return aktif; }
    public void setAktif(Boolean aktif) { this.aktif = aktif; }
    public OffsetDateTime getOlusturulmaZamani() { return olusturulmaZamani; }
    public OffsetDateTime getGuncellenmeZamani() { return guncellenmeZamani; }
}

