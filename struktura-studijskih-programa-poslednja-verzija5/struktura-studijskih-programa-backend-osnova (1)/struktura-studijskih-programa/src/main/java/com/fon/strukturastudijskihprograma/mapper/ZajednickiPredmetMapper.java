package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.ZajednickiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.request.ZajednickiPredmetRequest;
import com.fon.strukturastudijskihprograma.model.ZajednickiPredmet;
import org.springframework.stereotype.Component;

@Component
public class ZajednickiPredmetMapper {

    public ZajednickiPredmetDto toDto(
            ZajednickiPredmet zajednickiPredmet) {

        ZajednickiPredmetDto dto
                = new ZajednickiPredmetDto();

        dto.setId(zajednickiPredmet.getId());

        dto.setGodinaStudija(
                zajednickiPredmet.getGodinaStudija()
        );

        dto.setObavezan(
                zajednickiPredmet.getObavezan()
        );

        dto.setSemestar(
                zajednickiPredmet.getSemestar()
        );

        if (zajednickiPredmet.getStudijskiProgram() != null) {

            dto.setStudijskiProgramId(
                    zajednickiPredmet
                            .getStudijskiProgram()
                            .getId()
            );

            dto.setStudijskiProgramNaziv(
                    zajednickiPredmet
                            .getStudijskiProgram()
                            .getNaziv()
            );
        }

        if (zajednickiPredmet.getPredmet() != null) {

            dto.setPredmetId(
                    zajednickiPredmet
                            .getPredmet()
                            .getId()
            );

            dto.setPredmetNaziv(
                    zajednickiPredmet
                            .getPredmet()
                            .getNaziv()
            );

            dto.setEspb(
                    zajednickiPredmet
                            .getPredmet()
                            .getEspb()
            );
        }

        return dto;
    }

    public void updateEntity(
            ZajednickiPredmet zajednickiPredmet,
            ZajednickiPredmetRequest request) {

        zajednickiPredmet.setGodinaStudija(
                request.getGodinaStudija()
        );

        zajednickiPredmet.setObavezan(
                request.getObavezan()
        );

        zajednickiPredmet.setSemestar(
                request.getSemestar()
        );
    }
}
