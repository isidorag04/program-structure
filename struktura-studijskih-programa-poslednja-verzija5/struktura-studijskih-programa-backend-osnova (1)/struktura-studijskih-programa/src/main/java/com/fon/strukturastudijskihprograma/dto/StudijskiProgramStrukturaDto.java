/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import java.util.ArrayList;
import java.util.List;

public class StudijskiProgramStrukturaDto {

    private Long id;
    private String naziv;
    private Integer brojGodina;
    private Integer ukupnoEspb;

    private List<ModulStrukturaDto> moduli
            = new ArrayList<>();

    public StudijskiProgramStrukturaDto() {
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

    public Integer getBrojGodina() {
        return brojGodina;
    }

    public void setBrojGodina(Integer brojGodina) {
        this.brojGodina = brojGodina;
    }

    public Integer getUkupnoEspb() {
        return ukupnoEspb;
    }

    public void setUkupnoEspb(Integer ukupnoEspb) {
        this.ukupnoEspb = ukupnoEspb;
    }

    public List<ModulStrukturaDto> getModuli() {
        return moduli;
    }

    public void setModuli(
            List<ModulStrukturaDto> moduli) {

        this.moduli = moduli;
    }
}
