package com.fon.strukturastudijskihprograma.dto;

public class ModulskiPredmetDto {

    private Long id;
    private Integer godinaStudija;
    private Boolean obavezan;
    private Integer semestar;

    private Long modulId;
    private String modulNaziv;

    private Long predmetId;
    private String predmetNaziv;

    public ModulskiPredmetDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getModulNaziv() {
        return modulNaziv;
    }

    public void setModulNaziv(String modulNaziv) {
        this.modulNaziv = modulNaziv;
    }

    public Long getPredmetId() {
        return predmetId;
    }

    public void setPredmetId(Long predmetId) {
        this.predmetId = predmetId;
    }

    public String getPredmetNaziv() {
        return predmetNaziv;
    }

    public void setPredmetNaziv(String predmetNaziv) {
        this.predmetNaziv = predmetNaziv;
    }
}
