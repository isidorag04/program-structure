package com.fon.strukturastudijskihprograma.mapper;

import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaRequest;
import com.fon.strukturastudijskihprograma.model.IzbornaPozicija;
import org.springframework.stereotype.Component;

@Component
public class IzbornaPozicijaMapper {

    public IzbornaPozicijaDto toDto(
            IzbornaPozicija izbornaPozicija) {

        IzbornaPozicijaDto dto
                = new IzbornaPozicijaDto();

        dto.setId(izbornaPozicija.getId());
        dto.setNaziv(izbornaPozicija.getNaziv());
        dto.setBrojKojiSeBira(
                izbornaPozicija.getBrojKojiSeBira()
        );
        dto.setSemestar(izbornaPozicija.getSemestar());

        if (izbornaPozicija.getModul() != null) {
            dto.setModulId(
                    izbornaPozicija.getModul().getId()
            );

            dto.setModulNaziv(
                    izbornaPozicija.getModul().getNaziv()
            );
        }

        return dto;
    }

    public void updateEntity(
            IzbornaPozicija izbornaPozicija,
            IzbornaPozicijaRequest request) {

        izbornaPozicija.setNaziv(
                request.getNaziv().trim()
        );

        izbornaPozicija.setBrojKojiSeBira(
                request.getBrojKojiSeBira()
        );

        izbornaPozicija.setSemestar(
                request.getSemestar()
        );
    }
}
