/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import java.util.ArrayList;
import java.util.List;

public class ModulStrukturaDto {

    private Long id;
    private String naziv;

    private List<GodinaStrukturaDto> godine
            = new ArrayList<>();

    public ModulStrukturaDto() {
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

    public List<GodinaStrukturaDto> getGodine() {
        return godine;
    }

    public void setGodine(
            List<GodinaStrukturaDto> godine) {

        this.godine = godine;
    }
}
