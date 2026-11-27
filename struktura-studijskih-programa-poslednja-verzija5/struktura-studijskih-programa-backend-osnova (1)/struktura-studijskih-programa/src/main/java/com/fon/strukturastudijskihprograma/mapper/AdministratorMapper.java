package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.AdministratorDto;
import com.fon.strukturastudijskihprograma.dto.AdministratorRequest;
import com.fon.strukturastudijskihprograma.model.Administrator;
import org.springframework.stereotype.Component;

@Component
public class AdministratorMapper {

    public AdministratorDto toDto(Administrator administrator) {

        AdministratorDto dto = new AdministratorDto();

        dto.setId(administrator.getId());
        dto.setUsername(administrator.getUsername());
        dto.setIme(administrator.getIme());
        dto.setPrezime(administrator.getPrezime());

        if (administrator.getStudijskiProgram() != null) {
            dto.setStudijskiProgramId(
                    administrator.getStudijskiProgram().getId()
            );

            dto.setStudijskiProgramNaziv(
                    administrator.getStudijskiProgram().getNaziv()
            );
        }

        return dto;
    }

    public void updateEntity(
            Administrator administrator,
            AdministratorRequest request) {

        administrator.setUsername(request.getUsername());
        administrator.setIme(request.getIme());
        administrator.setPrezime(request.getPrezime());
    }
}
