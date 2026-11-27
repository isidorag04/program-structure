package com.fon.strukturastudijskihprograma.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
        name = "izborna_stavka",
        uniqueConstraints = {
            @UniqueConstraint(
                    name = "uk_izborna_stavka_pozicija_predmet",
                    columnNames = {
                        "izborna_pozicija_id",
                        "predmet_id"
                    }
            ),
            @UniqueConstraint(
                    name = "uk_izborna_stavka_pozicija_redni_broj",
                    columnNames = {
                        "izborna_pozicija_id",
                        "redni_broj"
                    }
            )
        }
)
public class IzbornaStavka {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "redni_broj",
            nullable = false
    )
    private Integer redniBroj;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "izborna_pozicija_id",
            nullable = false
    )
    private IzbornaPozicija izbornaPozicija;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "predmet_id",
            nullable = false
    )
    private Predmet predmet;

    public IzbornaStavka() {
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

    public IzbornaPozicija getIzbornaPozicija() {
        return izbornaPozicija;
    }

    public void setIzbornaPozicija(
            IzbornaPozicija izbornaPozicija) {

        this.izbornaPozicija = izbornaPozicija;
    }

    public Predmet getPredmet() {
        return predmet;
    }

    public void setPredmet(Predmet predmet) {
        this.predmet = predmet;
    }
}
