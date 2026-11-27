package com.fon.strukturastudijskihprograma.dto;

public class IzbornaPozicijaDto {

    private Long id;
    private String naziv;
    private Integer brojKojiSeBira;
    private Integer semestar;

    private Long modulId;
    private String modulNaziv;

    public IzbornaPozicijaDto() {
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

    public Integer getBrojKojiSeBira() {
        return brojKojiSeBira;
    }

    public void setBrojKojiSeBira(Integer brojKojiSeBira) {
        this.brojKojiSeBira = brojKojiSeBira;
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
}
