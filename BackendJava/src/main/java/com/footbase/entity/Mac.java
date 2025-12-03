package com.footbase.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "maclar", indexes = {
        @Index(name = "idx_mac_tarih", columnList = "tarih"),
        @Index(name = "idx_mac_lig_sezon", columnList = "lig,sezon"),
        @Index(name = "idx_mac_durum", columnList = "durum")
})
public class Mac {
    public enum Durum { PLANLANAN, CANLI, BITTI, ERTELENDI, IPTAL }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "ev_sahibi_takim_id", nullable = false)
    private Takim evSahibiTakim;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "deplasman_takimi_id", nullable = false)
    private Takim deplasmanTakimi;

    @NotNull
    @Column(nullable = false)
    private OffsetDateTime tarih;

    @NotBlank
    @Column(nullable = false)
    private String mekan;

    @NotBlank
    @Column(nullable = false)
    private String lig;

    @NotBlank
    @Column(nullable = false)
    private String sezon;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Durum durum = Durum.PLANLANAN;

    @Column(name = "skor_ev", nullable = false)
    private Integer skorEv = 0;

    @Column(name = "skor_dep", nullable = false)
    private Integer skorDep = 0;

    @Min(0)
    private Integer seyirci;

    @NotBlank
    @Column(name = "hakem_adi", nullable = false)
    private String hakemAdi;

    @NotBlank
    @Column(name = "hakem_milliyeti", nullable = false)
    private String hakemMilliyeti;

    @Column(name = "api_id", unique = true)
    private Integer apiId;

    @CreationTimestamp
    @Column(name = "olusturulma_zamani", nullable = false, updatable = false)
    private OffsetDateTime olusturulmaZamani;

    @UpdateTimestamp
    @Column(name = "guncellenme_zamani", nullable = false)
    private OffsetDateTime guncellenmeZamani;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Takim getEvSahibiTakim() { return evSahibiTakim; }
    public void setEvSahibiTakim(Takim evSahibiTakim) { this.evSahibiTakim = evSahibiTakim; }
    public Takim getDeplasmanTakimi() { return deplasmanTakimi; }
    public void setDeplasmanTakimi(Takim deplasmanTakimi) { this.deplasmanTakimi = deplasmanTakimi; }
    public OffsetDateTime getTarih() { return tarih; }
    public void setTarih(OffsetDateTime tarih) { this.tarih = tarih; }
    public String getMekan() { return mekan; }
    public void setMekan(String mekan) { this.mekan = mekan; }
    public String getLig() { return lig; }
    public void setLig(String lig) { this.lig = lig; }
    public String getSezon() { return sezon; }
    public void setSezon(String sezon) { this.sezon = sezon; }
    public Durum getDurum() { return durum; }
    public void setDurum(Durum durum) { this.durum = durum; }
    public Integer getSkorEv() { return skorEv; }
    public void setSkorEv(Integer skorEv) { this.skorEv = skorEv; }
    public Integer getSkorDep() { return skorDep; }
    public void setSkorDep(Integer skorDep) { this.skorDep = skorDep; }
    public Integer getSeyirci() { return seyirci; }
    public void setSeyirci(Integer seyirci) { this.seyirci = seyirci; }
    public String getHakemAdi() { return hakemAdi; }
    public void setHakemAdi(String hakemAdi) { this.hakemAdi = hakemAdi; }
    public String getHakemMilliyeti() { return hakemMilliyeti; }
    public void setHakemMilliyeti(String hakemMilliyeti) { this.hakemMilliyeti = hakemMilliyeti; }
    public Integer getApiId() { return apiId; }
    public void setApiId(Integer apiId) { this.apiId = apiId; }
    public OffsetDateTime getOlusturulmaZamani() { return olusturulmaZamani; }
    public OffsetDateTime getGuncellenmeZamani() { return guncellenmeZamani; }
}


