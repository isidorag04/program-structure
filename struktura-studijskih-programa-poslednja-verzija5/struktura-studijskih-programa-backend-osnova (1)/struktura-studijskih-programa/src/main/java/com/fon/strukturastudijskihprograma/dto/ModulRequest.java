/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ModulRequest {

    @NotBlank(message = "Naziv modula je obavezan.")
    @Size(
            min = 2,
            max = 100,
            message = "Naziv modula mora imati između 2 i 100 karaktera."
    )
    private String naziv;

    @NotNull(message = "Studijski program je obavezan.")
    private Long studijskiProgramId;

    public ModulRequest() {
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Long getStudijskiProgramId() {
        return studijskiProgramId;
    }

    public void setStudijskiProgramId(Long studijskiProgramId) {
        this.studijskiProgramId = studijskiProgramId;
    }
}
