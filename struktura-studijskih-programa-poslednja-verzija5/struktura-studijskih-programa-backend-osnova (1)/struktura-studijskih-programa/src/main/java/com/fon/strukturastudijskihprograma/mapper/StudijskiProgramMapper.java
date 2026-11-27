package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.StudijskiProgramDto;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramRequest;
import com.fon.strukturastudijskihprograma.model.StudijskiProgram;
import org.springframework.stereotype.Component;

@Component
public class StudijskiProgramMapper {

    public StudijskiProgramDto toDto(
            StudijskiProgram studijskiProgram) {

        StudijskiProgramDto dto =
                new StudijskiProgramDto();

        dto.setId(studijskiProgram.getId());
        dto.setNaziv(studijskiProgram.getNaziv());
        dto.setStepenStudija(
                studijskiProgram.getStepenStudija()
        );
        dto.setTrajanjeGodina(
                studijskiProgram.getTrajanjeGodina()
        );
        dto.setUkupnoEspb(
                studijskiProgram.getUkupnoEspb()
        );

        return dto;
    }

    public void updateEntity(
            StudijskiProgram studijskiProgram,
            StudijskiProgramRequest request) {

        studijskiProgram.setNaziv(
                request.getNaziv().trim()
        );

        studijskiProgram.setStepenStudija(
                request.getStepenStudija()
        );

        studijskiProgram.setTrajanjeGodina(
                request.getTrajanjeGodina()
        );

        studijskiProgram.setUkupnoEspb(
                request.getUkupnoEspb()
        );
    }
}
