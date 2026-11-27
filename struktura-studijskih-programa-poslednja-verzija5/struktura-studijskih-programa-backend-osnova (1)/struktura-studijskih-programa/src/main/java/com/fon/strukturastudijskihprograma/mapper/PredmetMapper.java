package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.PredmetDto;
import com.fon.strukturastudijskihprograma.dto.PredmetRequest;
import com.fon.strukturastudijskihprograma.model.Predmet;
import java.util.HashSet;
import org.springframework.stereotype.Component;

@Component
public class PredmetMapper {

    public PredmetDto toDto(Predmet predmet) {

        PredmetDto dto = new PredmetDto();

        dto.setId(predmet.getId());
        dto.setSifra(predmet.getSifra());
        dto.setNaziv(predmet.getNaziv());
        dto.setEspb(predmet.getEspb());

        dto.setObliciNastave(
                new HashSet<>(predmet.getObliciNastave())
        );

        return dto;
    }

    public void updateEntity(
            Predmet predmet,
            PredmetRequest request) {

        predmet.setSifra(request.getSifra().trim());
        predmet.setNaziv(request.getNaziv().trim());
        predmet.setEspb(request.getEspb());

        predmet.setObliciNastave(
                new HashSet<>(request.getObliciNastave())
        );
    }
}
