package com.fon.strukturastudijskihprograma.model;

import com.fon.strukturastudijskihprograma.enums.OblikNastave;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "predmet")
public class Predmet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String sifra;

    @Column(nullable = false, length=150)
    private String naziv;

    @Column(nullable = false)
    private Integer espb;

    @ElementCollection(targetClass = OblikNastave.class)
    @CollectionTable(name = "predmet_oblik_nastave", joinColumns = @JoinColumn(name = "predmet_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "oblik_nastave", nullable = false)
    private Set<OblikNastave> obliciNastave = new HashSet<>();

    public Predmet() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Integer getEspb() {
        return espb;
    }

    public void setEspb(Integer espb) {
        this.espb = espb;
    }

    public Set<OblikNastave> getObliciNastave() {
        return obliciNastave;
    }

    public void setObliciNastave(Set<OblikNastave> obliciNastave) {
        this.obliciNastave = obliciNastave;
    }
}
