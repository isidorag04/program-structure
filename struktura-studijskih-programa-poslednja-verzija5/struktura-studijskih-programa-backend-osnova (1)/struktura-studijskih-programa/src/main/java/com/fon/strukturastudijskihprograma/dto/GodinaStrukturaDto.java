/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import java.util.ArrayList;
import java.util.List;

public class GodinaStrukturaDto {

    private Integer godinaStudija;

    private List<PredmetDto> obavezniPredmeti
            = new ArrayList<>();

    private List<IzbornaPozicijaStrukturaDto> izbornePozicije
            = new ArrayList<>();

    public GodinaStrukturaDto() {
    }

    public Integer getGodinaStudija() {
        return godinaStudija;
    }

    public void setGodinaStudija(Integer godinaStudija) {
        this.godinaStudija = godinaStudija;
    }

    public List<PredmetDto> getObavezniPredmeti() {
        return obavezniPredmeti;
    }

    public void setObavezniPredmeti(
            List<PredmetDto> obavezniPredmeti) {

        this.obavezniPredmeti = obavezniPredmeti;
    }

    public List<IzbornaPozicijaStrukturaDto> getIzbornePozicije() {
        return izbornePozicije;
    }

    public void setIzbornePozicije(
            List<IzbornaPozicijaStrukturaDto> izbornePozicije) {

        this.izbornePozicije = izbornePozicije;
    }
}
