package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.ModulskiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.ModulskiPredmetRequest;
import com.fon.strukturastudijskihprograma.model.ModulskiPredmet;
import org.springframework.stereotype.Component;

@Component
public class ModulskiPredmetMapper {

    public ModulskiPredmetDto toDto(
            ModulskiPredmet modulskiPredmet) {

        ModulskiPredmetDto dto
                = new ModulskiPredmetDto();

        dto.setId(modulskiPredmet.getId());
        dto.setGodinaStudija(
                modulskiPredmet.getGodinaStudija()
        );
        dto.setObavezan(
                modulskiPredmet.getObavezan()
        );
        dto.setSemestar(
                modulskiPredmet.getSemestar()
        );

        if (modulskiPredmet.getModul() != null) {
            dto.setModulId(
                    modulskiPredmet.getModul().getId()
            );
            dto.setModulNaziv(
                    modulskiPredmet.getModul().getNaziv()
            );
        }

        if (modulskiPredmet.getPredmet() != null) {
            dto.setPredmetId(
                    modulskiPredmet.getPredmet().getId()
            );
            dto.setPredmetNaziv(
                    modulskiPredmet.getPredmet().getNaziv()
            );
        }

        return dto;
    }

    public void updateEntity(
            ModulskiPredmet modulskiPredmet,
            ModulskiPredmetRequest request) {

        modulskiPredmet.setGodinaStudija(
                request.getGodinaStudija()
        );
        modulskiPredmet.setObavezan(
                request.getObavezan()
        );
        modulskiPredmet.setSemestar(
                request.getSemestar()
        );
    }
}
