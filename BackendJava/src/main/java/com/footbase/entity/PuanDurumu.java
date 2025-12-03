package com.footbase.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "puan_durumu", indexes = {
        @Index(name = "idx_puan_takim", columnList = "takim_id"),
        @Index(name = "idx_puan_lig_sezon", columnList = "lig_id,sezon")
})
public class PuanDurumu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "takim_id", nullable = false)
    private Takim takim;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "lig_id", nullable = false)
    private Lig lig;

    @NotNull
    @Column(nullable = false)
    private Integer sezon;

    @Column(nullable = false)
    private Integer sira = 0;

    @Column(nullable = false)
    private Integer puan = 0;

    @Column(nullable = false)
    private Integer oynanan = 0;

    @Column(nullable = false)
    private Integer galibiyet = 0;

    @Column(nullable = false)
    private Integer beraberlik = 0;

    @Column(nullable = false)
    private Integer maglubiyet = 0;

    @Column(name = "atilan_gol", nullable = false)
    private Integer atilanGol = 0;

    @Column(name = "yenilen_gol", nullable = false)
    private Integer yenilenGol = 0;

    @Column(name = "gol_farki", nullable = false)
    private Integer golFarki = 0;

    @Column(nullable = false)
    private String form = "";

    @CreationTimestamp
    @Column(name = "olusturulma_zamani", nullable = false, updatable = false)
    private OffsetDateTime olusturulmaZamani;

    @UpdateTimestamp
    @Column(name = "guncellenme_zamani", nullable = false)
    private OffsetDateTime guncellenmeZamani;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Takim getTakim() { return takim; }
    public void setTakim(Takim takim) { this.takim = takim; }
    public Lig getLig() { return lig; }
    public void setLig(Lig lig) { this.lig = lig; }
    public Integer getSezon() { return sezon; }
    public void setSezon(Integer sezon) { this.sezon = sezon; }
    public Integer getSira() { return sira; }
    public void setSira(Integer sira) { this.sira = sira; }
    public Integer getPuan() { return puan; }
    public void setPuan(Integer puan) { this.puan = puan; }
    public Integer getOynanan() { return oynanan; }
    public void setOynanan(Integer oynanan) { this.oynanan = oynanan; }
    public Integer getGalibiyet() { return galibiyet; }
    public void setGalibiyet(Integer galibiyet) { this.galibiyet = galibiyet; }
    public Integer getBeraberlik() { return beraberlik; }
    public void setBeraberlik(Integer beraberlik) { this.beraberlik = beraberlik; }
    public Integer getMaglubiyet() { return maglubiyet; }
    public void setMaglubiyet(Integer maglubiyet) { this.maglubiyet = maglubiyet; }
    public Integer getAtilanGol() { return atilanGol; }
    public void setAtilanGol(Integer atilanGol) { this.atilanGol = atilanGol; }
    public Integer getYenilenGol() { return yenilenGol; }
    public void setYenilenGol(Integer yenilenGol) { this.yenilenGol = yenilenGol; }
    public Integer getGolFarki() { return golFarki; }
    public void setGolFarki(Integer golFarki) { this.golFarki = golFarki; }
    public String getForm() { return form; }
    public void setForm(String form) { this.form = form; }
    public OffsetDateTime getOlusturulmaZamani() { return olusturulmaZamani; }
    public OffsetDateTime getGuncellenmeZamani() { return guncellenmeZamani; }
}

