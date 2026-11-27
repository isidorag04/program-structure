package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.ModulDto;
import com.fon.strukturastudijskihprograma.dto.ModulRequest;
import com.fon.strukturastudijskihprograma.model.Modul;
import org.springframework.stereotype.Component;

@Component
public class ModulMapper {

    public ModulDto toDto(Modul modul) {

        ModulDto dto = new ModulDto();

        dto.setId(modul.getId());
        dto.setNaziv(modul.getNaziv());

        if (modul.getStudijskiProgram() != null) {
            dto.setStudijskiProgramId(
                    modul.getStudijskiProgram().getId()
            );

            dto.setStudijskiProgramNaziv(
                    modul.getStudijskiProgram().getNaziv()
            );
        }

        return dto;
    }

    public void updateEntity(
            Modul modul,
            ModulRequest request) {

        modul.setNaziv(request.getNaziv().trim());
    }
}
