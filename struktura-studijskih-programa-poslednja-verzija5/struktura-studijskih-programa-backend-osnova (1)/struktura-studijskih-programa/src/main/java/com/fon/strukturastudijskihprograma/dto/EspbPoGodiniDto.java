package com.fon.strukturastudijskihprograma.dto;

public class EspbPoGodiniDto {

    private Integer godinaStudija;

    private Integer zajednickiEspb;

    private Integer obavezniEspb;

    private Integer izborniEspb;

    private Integer ukupnoEspb;

    public EspbPoGodiniDto() {
    }

    public EspbPoGodiniDto(
            Integer godinaStudija,
            Integer zajednickiEspb,
            Integer obavezniEspb,
            Integer izborniEspb,
            Integer ukupnoEspb) {

        this.godinaStudija = godinaStudija;
        this.zajednickiEspb = zajednickiEspb;
        this.obavezniEspb = obavezniEspb;
        this.izborniEspb = izborniEspb;
        this.ukupnoEspb = ukupnoEspb;
    }

    public Integer getGodinaStudija() {
        return godinaStudija;
    }

    public void setGodinaStudija(Integer godinaStudija) {
        this.godinaStudija = godinaStudija;
    }

    public Integer getZajednickiEspb() {
        return zajednickiEspb;
    }

    public void setZajednickiEspb(Integer zajednickiEspb) {
        this.zajednickiEspb = zajednickiEspb;
    }

    public Integer getObavezniEspb() {
        return obavezniEspb;
    }

    public void setObavezniEspb(Integer obavezniEspb) {
        this.obavezniEspb = obavezniEspb;
    }

    public Integer getIzborniEspb() {
        return izborniEspb;
    }

    public void setIzborniEspb(Integer izborniEspb) {
        this.izborniEspb = izborniEspb;
    }

    public Integer getUkupnoEspb() {
        return ukupnoEspb;
    }

    public void setUkupnoEspb(Integer ukupnoEspb) {
        this.ukupnoEspb = ukupnoEspb;
    }
}
