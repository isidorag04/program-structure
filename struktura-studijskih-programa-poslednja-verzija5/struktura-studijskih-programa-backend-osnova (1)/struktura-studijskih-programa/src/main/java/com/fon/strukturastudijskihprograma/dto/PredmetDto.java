package com.fon.strukturastudijskihprograma.dto;

import com.fon.strukturastudijskihprograma.enums.OblikNastave;
import java.util.HashSet;
import java.util.Set;

public class PredmetDto {

    private Long id;
    private String sifra;
    private String naziv;
    private Integer espb;
    private Set<OblikNastave> obliciNastave = new HashSet<>();

    public PredmetDto() {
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
