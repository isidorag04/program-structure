package com.fon.strukturastudijskihprograma.dto;

public class IzbornaStavkaDto {

    private Long id;
    private Integer redniBroj;

    private Long izbornaPozicijaId;
    private String izbornaPozicijaNaziv;

    private Long predmetId;
    private String predmetNaziv;
    private String predmetSifra;

    public IzbornaStavkaDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRedniBroj() {
        return redniBroj;
    }

    public void setRedniBroj(Integer redniBroj) {
        this.redniBroj = redniBroj;
    }

    public Long getIzbornaPozicijaId() {
        return izbornaPozicijaId;
    }

    public void setIzbornaPozicijaId(Long izbornaPozicijaId) {
        this.izbornaPozicijaId = izbornaPozicijaId;
    }

    public String getIzbornaPozicijaNaziv() {
        return izbornaPozicijaNaziv;
    }

    public void setIzbornaPozicijaNaziv(
            String izbornaPozicijaNaziv) {

        this.izbornaPozicijaNaziv
                = izbornaPozicijaNaziv;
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

    public String getPredmetSifra() {
        return predmetSifra;
    }

    public void setPredmetSifra(String predmetSifra) {
        this.predmetSifra = predmetSifra;
    }
}
