/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import com.fon.strukturastudijskihprograma.enums.StepenStudija;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StudijskiProgramRequest {

    @NotBlank(message = "Naziv studijskog programa je obavezan.")
    @Size(
            min = 2,
            max = 150,
            message = "Naziv studijskog programa mora imati između 2 i 150 karaktera."
    )
    private String naziv;

    @NotNull(message = "Stepen studija je obavezan.")
    private StepenStudija stepenStudija;

    @NotNull(message = "Trajanje studija je obavezno.")
    @Min(
            value = 1,
            message = "Studijski program mora trajati najmanje jednu godinu."
    )
    @Max(
            value = 4,
            message = "Studijski program može trajati najviše četiri godine."
    )
    private Integer trajanjeGodina;

    @NotNull(message = "Ukupan broj ESPB bodova je obavezan.")
    @Min(
            value = 60,
            message = "Studijski program mora imati najmanje 60 ESPB bodova."
    )
    @Max(
            value = 240,
            message = "Studijski program može imati najviše 240 ESPB bodova."
    )
    private Integer ukupnoEspb;

    public StudijskiProgramRequest() {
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
