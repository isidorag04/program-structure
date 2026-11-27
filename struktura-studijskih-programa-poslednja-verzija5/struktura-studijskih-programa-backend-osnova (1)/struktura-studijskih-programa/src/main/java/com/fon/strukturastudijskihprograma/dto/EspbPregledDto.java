/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import java.util.ArrayList;
import java.util.List;

public class EspbPregledDto {

    private Long studijskiProgramId;
    private String studijskiProgramNaziv;

    private Long modulId;
    private String modulNaziv;

    private Integer deklarisaniUkupnoEspb;
    private Integer izracunatiUkupnoEspb;
    private Boolean ispravanUkupanBrojEspb;

    private List<EspbPoGodiniDto> espbPoGodinama
            = new ArrayList<>();

    public EspbPregledDto() {
    }

    public Long getStudijskiProgramId() {
        return studijskiProgramId;
    }

    public void setStudijskiProgramId(
            Long studijskiProgramId) {

        this.studijskiProgramId = studijskiProgramId;
    }

    public String getStudijskiProgramNaziv() {
        return studijskiProgramNaziv;
    }

    public void setStudijskiProgramNaziv(
            String studijskiProgramNaziv) {

        this.studijskiProgramNaziv
                = studijskiProgramNaziv;
    }

    public Long getModulId() {
        return modulId;
    }

    public void setModulId(Long modulId) {
        this.modulId = modulId;
    }

    public String getModulNaziv() {
        return modulNaziv;
    }

    public void setModulNaziv(String modulNaziv) {
        this.modulNaziv = modulNaziv;
    }

    public Integer getDeklarisaniUkupnoEspb() {
        return deklarisaniUkupnoEspb;
    }

    public void setDeklarisaniUkupnoEspb(
            Integer deklarisaniUkupnoEspb) {

        this.deklarisaniUkupnoEspb
                = deklarisaniUkupnoEspb;
    }

    public Integer getIzracunatiUkupnoEspb() {
        return izracunatiUkupnoEspb;
    }

    public void setIzracunatiUkupnoEspb(
            Integer izracunatiUkupnoEspb) {

        this.izracunatiUkupnoEspb
                = izracunatiUkupnoEspb;
    }

    public Boolean getIspravanUkupanBrojEspb() {
        return ispravanUkupanBrojEspb;
    }

    public void setIspravanUkupanBrojEspb(
            Boolean ispravanUkupanBrojEspb) {

        this.ispravanUkupanBrojEspb
                = ispravanUkupanBrojEspb;
    }

    public List<EspbPoGodiniDto> getEspbPoGodinama() {
        return espbPoGodinama;
    }

    public void setEspbPoGodinama(
            List<EspbPoGodiniDto> espbPoGodinama) {

        this.espbPoGodinama = espbPoGodinama;
    }
}
