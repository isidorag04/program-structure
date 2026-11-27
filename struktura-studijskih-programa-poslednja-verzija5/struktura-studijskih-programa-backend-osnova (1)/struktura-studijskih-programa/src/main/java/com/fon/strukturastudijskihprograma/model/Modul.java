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
        name = "modul",
        uniqueConstraints = {
            @UniqueConstraint(
                    name = "uk_modul_naziv_studijski_program",
                    columnNames = {
                        "naziv",
                        "studijski_program_id"
                    }
            )
        }
)
public class Modul {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String naziv;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "studijski_program_id",
            nullable = false
    )
    private StudijskiProgram studijskiProgram;

    @OneToMany(
            mappedBy = "modul",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ModulskiPredmet> modulskiPredmeti
            = new ArrayList<>();

    @OneToMany(
            mappedBy = "modul",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<IzbornaPozicija> izbornePozicije
            = new ArrayList<>();

    public Modul() {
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

    public StudijskiProgram getStudijskiProgram() {
        return studijskiProgram;
    }

    public void setStudijskiProgram(
            StudijskiProgram studijskiProgram) {

        this.studijskiProgram = studijskiProgram;
    }

    public List<ModulskiPredmet> getModulskiPredmeti() {
        return modulskiPredmeti;
    }

    public void setModulskiPredmeti(
            List<ModulskiPredmet> modulskiPredmeti) {

        this.modulskiPredmeti = modulskiPredmeti;
    }

    public List<IzbornaPozicija> getIzbornePozicije() {
        return izbornePozicije;
    }

    public void setIzbornePozicije(
            List<IzbornaPozicija> izbornePozicije) {

        this.izbornePozicije = izbornePozicije;
    }
}
