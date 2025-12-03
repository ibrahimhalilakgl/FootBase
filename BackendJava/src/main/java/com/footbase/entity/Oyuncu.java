package com.footbase.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "oyuncular", indexes = {
        @Index(name = "idx_oyuncu_ad", columnList = "ad"),
        @Index(name = "idx_oyuncu_pozisyon", columnList = "pozisyon"),
        @Index(name = "idx_oyuncu_takim", columnList = "takim_id")
})
public class Oyuncu {
    public enum Pozisyon { KALECI, DEFANS, ORTA_SAHA, FORVET }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String ad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Pozisyon pozisyon;

    @NotNull
    @Min(16)
    @Max(45)
    @Column(nullable = false)
    private Integer yas;

    @NotBlank
    @Column(nullable = false)
    private String milliyet;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "takim_id", nullable = false)
    private Takim takim;

    @NotNull
    @Min(1)
    @Max(99)
    @Column(name = "forma_numarasi", nullable = false)
    private Integer formaNumarasi;

    @Column(nullable = false)
    private Integer goller = 0;

    @Column(nullable = false)
    private Integer asistler = 0;

    @Column(nullable = false)
    private Integer maclar = 0;

    @Column(name = "sari_kartlar", nullable = false)
    private Integer sariKartlar = 0;

    @Column(name = "kirmizi_kartlar", nullable = false)
    private Integer kirmiziKartlar = 0;

    private String gorsel;

    @Column(name = "api_id", unique = true)
    private Integer apiId;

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
    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }
    public Pozisyon getPozisyon() { return pozisyon; }
    public void setPozisyon(Pozisyon pozisyon) { this.pozisyon = pozisyon; }
    public Integer getYas() { return yas; }
    public void setYas(Integer yas) { this.yas = yas; }
    public String getMilliyet() { return milliyet; }
    public void setMilliyet(String milliyet) { this.milliyet = milliyet; }
    public Takim getTakim() { return takim; }
    public void setTakim(Takim takim) { this.takim = takim; }
    public Integer getFormaNumarasi() { return formaNumarasi; }
    public void setFormaNumarasi(Integer formaNumarasi) { this.formaNumarasi = formaNumarasi; }
    public Integer getGoller() { return goller; }
    public void setGoller(Integer goller) { this.goller = goller; }
    public Integer getAsistler() { return asistler; }
    public void setAsistler(Integer asistler) { this.asistler = asistler; }
    public Integer getMaclar() { return maclar; }
    public void setMaclar(Integer maclar) { this.maclar = maclar; }
    public Integer getSariKartlar() { return sariKartlar; }
    public void setSariKartlar(Integer sariKartlar) { this.sariKartlar = sariKartlar; }
    public Integer getKirmiziKartlar() { return kirmiziKartlar; }
    public void setKirmiziKartlar(Integer kirmiziKartlar) { this.kirmiziKartlar = kirmiziKartlar; }
    public String getGorsel() { return gorsel; }
    public void setGorsel(String gorsel) { this.gorsel = gorsel; }
    public Integer getApiId() { return apiId; }
    public void setApiId(Integer apiId) { this.apiId = apiId; }
    public Boolean getAktif() { return aktif; }
    public void setAktif(Boolean aktif) { this.aktif = aktif; }
    public OffsetDateTime getOlusturulmaZamani() { return olusturulmaZamani; }
    public OffsetDateTime getGuncellenmeZamani() { return guncellenmeZamani; }
}


