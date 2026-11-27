package com.fon.strukturastudijskihprograma.dto;

import com.fon.strukturastudijskihprograma.enums.StepenStudija;

public class StudijskiProgramDto {

    private Long id;
    private String naziv;
    private StepenStudija stepenStudija;
    private Integer trajanjeGodina;
    private Integer ukupnoEspb;

    public StudijskiProgramDto() {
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

    public void setStepenStudija(StepenStudija stepenStudija) {
        this.stepenStudija = stepenStudija;
    }

    public Integer getTrajanjeGodina() {
        return trajanjeGodina;
    }

    public void setTrajanjeGodina(Integer trajanjeGodina) {
        this.trajanjeGodina = trajanjeGodina;
    }

    public Integer getUkupnoEspb() {
        return ukupnoEspb;
    }

    public void setUkupnoEspb(Integer ukupnoEspb) {
        this.ukupnoEspb = ukupnoEspb;
    }
}
