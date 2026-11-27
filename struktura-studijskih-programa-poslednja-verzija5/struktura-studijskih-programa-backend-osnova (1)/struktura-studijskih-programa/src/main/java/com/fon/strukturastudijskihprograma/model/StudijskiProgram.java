package com.fon.strukturastudijskihprograma.model;

import com.fon.strukturastudijskihprograma.enums.StepenStudija;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "studijski_program")
public class StudijskiProgram {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            nullable = false,
            unique = true,
            length = 150
    )
    private String naziv;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StepenStudija stepenStudija;

    @Column(nullable = false)
    private Integer trajanjeGodina;

    @Column(nullable = false)
    private Integer ukupnoEspb;

    @OneToMany(
            mappedBy = "studijskiProgram",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Modul> moduli = new ArrayList<>();

    @OneToMany(
            mappedBy = "studijskiProgram",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Administrator> administratori
            = new ArrayList<>();

    public StudijskiProgram() {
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

    public StepenStudija getStepenStudija() {
        return stepenStudija;
    }

    public void setStepenStudija(
            StepenStudija stepenStudija) {

        this.stepenStudija = stepenStudija;
    }

    public Integer getTrajanjeGodina() {
        return trajanjeGodina;
    }

    public void setTrajanjeGodina(
            Integer trajanjeGodina) {

        this.trajanjeGodina = trajanjeGodina;
    }

    public Integer getUkupnoEspb() {
        return ukupnoEspb;
    }

    public void setUkupnoEspb(Integer ukupnoEspb) {
        this.ukupnoEspb = ukupnoEspb;
    }

    public List<Modul> getModuli() {
        return moduli;
    }

    public void setModuli(List<Modul> moduli) {
        this.moduli = moduli;
    }

    public List<Administrator> getAdministratori() {
        return administratori;
    }

    public void setAdministratori(
            List<Administrator> administratori) {

        this.administratori = administratori;
    }
}
