/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ModulskiPredmetRequest {

    @NotNull(message = "Godina studija je obavezna.")
    @Min(value = 1, message = "Godina studija mora biti najmanje 1.")
    @Max(value = 6, message = "Godina studija može biti najviše 6.")
    private Integer godinaStudija;

    @NotNull(message = "Mora biti navedeno da li je predmet obavezan.")
    private Boolean obavezan;

    @NotNull(message = "Semestar je obavezan.")
    @Min(value = 1, message = "Semestar mora biti najmanje 1.")
    @Max(value = 12, message = "Semestar može biti najviše 12.")
    private Integer semestar;

    @NotNull(message = "Modul je obavezan.")
    private Long modulId;

    @NotNull(message = "Predmet je obavezan.")
    private Long predmetId;

    public ModulskiPredmetRequest() {
    }

    public Integer getGodinaStudija() {
        return godinaStudija;
    }

    public void setGodinaStudija(Integer godinaStudija) {
        this.godinaStudija = godinaStudija;
    }

    public Boolean getObavezan() {
        return obavezan;
    }

    public void setObavezan(Boolean obavezan) {
        this.obavezan = obavezan;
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

    public Long getPredmetId() {
        return predmetId;
    }

    public void setPredmetId(Long predmetId) {
        this.predmetId = predmetId;
    }
}
