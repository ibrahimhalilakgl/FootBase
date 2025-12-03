package com.footbase.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "takimlar", indexes = {
        @Index(name = "idx_takim_ad", columnList = "ad"),
        @Index(name = "idx_takim_lig", columnList = "lig"),
        @Index(name = "idx_takim_kurulus", columnList = "kurulus_yili")
})
public class Takim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String ad;

    @NotBlank
    @Column(nullable = false)
    private String sehir;

    @NotBlank
    @Column(nullable = false)
    private String ulke;

    @Min(1800)
    @Max(3000)
    @Column(name = "kurulus_yili", nullable = false)
    private Integer kurulusYili;

    @NotBlank
    @Column(name = "stadyum_adi", nullable = false)
    private String stadyumAdi;

    @Min(1000)
    @Column(name = "stadyum_kapasitesi", nullable = false)
    private Integer stadyumKapasitesi;

    @NotBlank
    @Column(name = "renk_birincil", nullable = false)
    private String renkBirincil;

    @NotBlank
    @Column(name = "renk_ikincil", nullable = false)
    private String renkIkincil;

    @NotBlank
    @Column(name = "teknik_direktor_adi", nullable = false)
    private String teknikDirektorAdi;

    @NotBlank
    @Column(name = "teknik_direktor_milliyeti", nullable = false)
    private String teknikDirektorMilliyeti;

    @NotBlank
    @Column(nullable = false)
    private String lig;

    private String logo;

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
    public String getSehir() { return sehir; }
    public void setSehir(String sehir) { this.sehir = sehir; }
    public String getUlke() { return ulke; }
    public void setUlke(String ulke) { this.ulke = ulke; }
    public Integer getKurulusYili() { return kurulusYili; }
    public void setKurulusYili(Integer kurulusYili) { this.kurulusYili = kurulusYili; }
    public String getStadyumAdi() { return stadyumAdi; }
    public void setStadyumAdi(String stadyumAdi) { this.stadyumAdi = stadyumAdi; }
    public Integer getStadyumKapasitesi() { return stadyumKapasitesi; }
    public void setStadyumKapasitesi(Integer stadyumKapasitesi) { this.stadyumKapasitesi = stadyumKapasitesi; }
    public String getRenkBirincil() { return renkBirincil; }
    public void setRenkBirincil(String renkBirincil) { this.renkBirincil = renkBirincil; }
    public String getRenkIkincil() { return renkIkincil; }
    public void setRenkIkincil(String renkIkincil) { this.renkIkincil = renkIkincil; }
    public String getTeknikDirektorAdi() { return teknikDirektorAdi; }
    public void setTeknikDirektorAdi(String teknikDirektorAdi) { this.teknikDirektorAdi = teknikDirektorAdi; }
    public String getTeknikDirektorMilliyeti() { return teknikDirektorMilliyeti; }
    public void setTeknikDirektorMilliyeti(String teknikDirektorMilliyeti) { this.teknikDirektorMilliyeti = teknikDirektorMilliyeti; }
    public String getLig() { return lig; }
    public void setLig(String lig) { this.lig = lig; }
    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }
    public Boolean getAktif() { return aktif; }
    public void setAktif(Boolean aktif) { this.aktif = aktif; }
    public Integer getApiId() { return apiId; }
    public void setApiId(Integer apiId) { this.apiId = apiId; }
    public OffsetDateTime getOlusturulmaZamani() { return olusturulmaZamani; }
    public OffsetDateTime getGuncellenmeZamani() { return guncellenmeZamani; }
}


