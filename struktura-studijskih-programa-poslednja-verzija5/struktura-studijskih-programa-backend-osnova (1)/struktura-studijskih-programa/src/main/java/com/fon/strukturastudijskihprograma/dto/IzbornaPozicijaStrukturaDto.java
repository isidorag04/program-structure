/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import java.util.ArrayList;
import java.util.List;

public class IzbornaPozicijaStrukturaDto {

    private Long id;
    private String naziv;
    private Integer semestar;
    private Integer brojKojiSeBira;

    private List<PredmetDto> ponudjeniPredmeti
            = new ArrayList<>();

    public IzbornaPozicijaStrukturaDto() {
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

    public Integer getSemestar() {
        return semestar;
    }

    public void setSemestar(Integer semestar) {
        this.semestar = semestar;
    }

    public Integer getBrojKojiSeBira() {
        return brojKojiSeBira;
    }

    public void setBrojKojiSeBira(
            Integer brojKojiSeBira) {

        this.brojKojiSeBira = brojKojiSeBira;
    }

    public List<PredmetDto> getPonudjeniPredmeti() {
        return ponudjeniPredmeti;
    }

    public void setPonudjeniPredmeti(
            List<PredmetDto> ponudjeniPredmeti) {

        this.ponudjeniPredmeti = ponudjeniPredmeti;
    }
}
