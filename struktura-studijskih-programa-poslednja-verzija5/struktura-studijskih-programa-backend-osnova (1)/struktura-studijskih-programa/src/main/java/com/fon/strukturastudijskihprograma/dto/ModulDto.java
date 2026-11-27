package com.fon.strukturastudijskihprograma.dto;

public class ModulDto {

    private Long id;
    private String naziv;
    private Long studijskiProgramId;
    private String studijskiProgramNaziv;

    public ModulDto() {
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

    public Long getStudijskiProgramId() {
        return studijskiProgramId;
    }

    public void setStudijskiProgramId(Long studijskiProgramId) {
        this.studijskiProgramId = studijskiProgramId;
    }

    public String getStudijskiProgramNaziv() {
        return studijskiProgramNaziv;
    }

    public void setStudijskiProgramNaziv(
            String studijskiProgramNaziv) {

        this.studijskiProgramNaziv = studijskiProgramNaziv;
    }
}
