package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaRequest;
import com.fon.strukturastudijskihprograma.model.IzbornaStavka;
import org.springframework.stereotype.Component;

@Component
public class IzbornaStavkaMapper {

    public IzbornaStavkaDto toDto(
            IzbornaStavka izbornaStavka) {

        IzbornaStavkaDto dto
                = new IzbornaStavkaDto();

        dto.setId(izbornaStavka.getId());
        dto.setRedniBroj(
                izbornaStavka.getRedniBroj()
        );

        if (izbornaStavka.getIzbornaPozicija() != null) {

            dto.setIzbornaPozicijaId(
                    izbornaStavka
                            .getIzbornaPozicija()
                            .getId()
            );

            dto.setIzbornaPozicijaNaziv(
                    izbornaStavka
                            .getIzbornaPozicija()
                            .getNaziv()
            );
        }

        if (izbornaStavka.getPredmet() != null) {

            dto.setPredmetId(
                    izbornaStavka.getPredmet().getId()
            );

            dto.setPredmetNaziv(
                    izbornaStavka.getPredmet().getNaziv()
            );

            dto.setPredmetSifra(
                    izbornaStavka.getPredmet().getSifra()
            );
        }

        return dto;
    }

    public void updateEntity(
            IzbornaStavka izbornaStavka,
            IzbornaStavkaRequest request) {

        izbornaStavka.setRedniBroj(
                request.getRedniBroj()
        );
    }
}
