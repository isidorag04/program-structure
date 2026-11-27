package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaRequest;
import java.util.List;

public interface IzbornaStavkaService {

    List<IzbornaStavkaDto> findAll();

    List<IzbornaStavkaDto> findByIzbornaPozicijaId(
            Long izbornaPozicijaId
    );

    IzbornaStavkaDto findById(Long id);

    IzbornaStavkaDto create(
            IzbornaStavkaRequest request
    );

    IzbornaStavkaDto update(
            Long id,
            IzbornaStavkaRequest request
    );

    void delete(Long id);
}
