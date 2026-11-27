package com.fon.strukturastudijskihprograma.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "izborna_pozicija",
        uniqueConstraints = {
            @UniqueConstraint(
                    name = "uk_izborna_pozicija_naziv_semestar_modul",
                    columnNames = {
                        "naziv",
                        "semestar",
                        "modul_id"
                    }
            )
        }
)
public class IzbornaPozicija {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String naziv;

    @Column(nullable = false)
    private Integer brojKojiSeBira;

    @Column(nullable = false)
    private Integer semestar;

    /*
     * Ako izborna pozicija pripada konkretnom modulu,
     * ovo polje je popunjeno.
     *
     * Ako je izborna pozicija zajednička za cijeli
     * studijski program, modul ostaje null.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modul_id")
    private Modul modul;

    /*
     * Ako je izborna pozicija dio zajedničkog dijela,
     * vezana je direktno za studijski program.
     *
     * Kod postojećih modularnih izbornih pozicija
     * ovo polje ostaje null.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "studijski_program_id")
    private StudijskiProgram studijskiProgram;

    @OneToMany(
            mappedBy = "izbornaPozicija",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<IzbornaStavka> izborneStavke
            = new ArrayList<>();

    public IzbornaPozicija() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Integer getBrojKojiSeBira() {
        return brojKojiSeBira;
    }

    public void setBrojKojiSeBira(Integer brojKojiSeBira) {
        this.brojKojiSeBira = brojKojiSeBira;
    }

    public Integer getSemestar() {
        return semestar;
    }

    public void setSemestar(Integer semestar) {
        this.semestar = semestar;
    }

    public Modul getModul() {
        return modul;
    }

    public void setModul(Modul modul) {
        this.modul = modul;
    }

    public StudijskiProgram getStudijskiProgram() {
        return studijskiProgram;
    }

    public void setStudijskiProgram(
            StudijskiProgram studijskiProgram) {

        this.studijskiProgram = studijskiProgram;
    }

    public List<IzbornaStavka> getIzborneStavke() {
        return izborneStavke;
    }

    public void setIzborneStavke(
            List<IzbornaStavka> izborneStavke) {

        this.izborneStavke = izborneStavke;
    }
}