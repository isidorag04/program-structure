/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import com.fon.strukturastudijskihprograma.enums.OblikNastave;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.HashSet;
import java.util.Set;

public class PredmetRequest {

    @NotBlank(message = "Šifra predmeta je obavezna.")
    @Size(
            min = 2,
            max = 20,
            message = "Šifra predmeta mora imati između 2 i 20 karaktera."
    )
    private String sifra;

    @NotBlank(message = "Naziv predmeta je obavezan.")
    @Size(
            min = 2,
            max = 150,
            message = "Naziv predmeta mora imati između 2 i 150 karaktera."
    )
    private String naziv;

    @NotNull(message = "Broj ESPB bodova je obavezan.")
    @Min(value = 1, message = "Predmet mora imati najmanje 1 ESPB.")
    @Max(value = 30, message = "Predmet može imati najviše 30 ESPB.")
    private Integer espb;

    @NotEmpty(message = "Predmet mora imati najmanje jedan oblik nastave.")
    private Set<OblikNastave> obliciNastave = new HashSet<>();

    public PredmetRequest() {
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
