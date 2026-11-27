/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class IzbornaPozicijaRequest {

    @NotBlank(message = "Naziv izborne pozicije je obavezan.")
    @Size(
            min = 2,
            max = 100,
            message = "Naziv izborne pozicije mora imati između 2 i 100 karaktera."
    )
    private String naziv;

    @NotNull(message = "Broj predmeta koji se bira je obavezan.")
    @Min(
            value = 1,
            message = "Mora se birati najmanje jedan predmet."
    )
    private Integer brojKojiSeBira;

    @NotNull(message = "Semestar je obavezan.")
    @Min(
            value = 1,
            message = "Semestar mora biti najmanje 1."
    )
    @Max(
            value = 12,
            message = "Semestar može biti najviše 12."
    )
    private Integer semestar;

    @NotNull(message = "Modul je obavezan.")
    private Long modulId;

    public IzbornaPozicijaRequest() {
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

    public Long getModulId() {
        return modulId;
    }

    public void setModulId(Long modulId) {
        this.modulId = modulId;
    }
}
