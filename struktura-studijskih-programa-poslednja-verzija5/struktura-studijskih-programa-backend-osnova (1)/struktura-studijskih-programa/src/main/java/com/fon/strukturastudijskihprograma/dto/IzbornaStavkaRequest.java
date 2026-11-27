/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class IzbornaStavkaRequest {

    @NotNull(message = "Redni broj je obavezan.")
    @Min(
            value = 1,
            message = "Redni broj mora biti najmanje 1."
    )
    private Integer redniBroj;

    @NotNull(message = "Izborna pozicija je obavezna.")
    private Long izbornaPozicijaId;

    @NotNull(message = "Predmet je obavezan.")
    private Long predmetId;

    public IzbornaStavkaRequest() {
    }

    public Integer getRedniBroj() {
        return redniBroj;
    }

    public void setRedniBroj(Integer redniBroj) {
        this.redniBroj = redniBroj;
    }

    public Long getIzbornaPozicijaId() {
        return izbornaPozicijaId;
    }

    public void setIzbornaPozicijaId(
            Long izbornaPozicijaId) {

        this.izbornaPozicijaId
                = izbornaPozicijaId;
    }

    public Long getPredmetId() {
        return predmetId;
    }

    public void setPredmetId(Long predmetId) {
        this.predmetId = predmetId;
    }
}
