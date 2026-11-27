package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.PredmetDto;
import com.fon.strukturastudijskihprograma.dto.PredmetRequest;
import java.util.List;

public interface PredmetService {

    List<PredmetDto> findAll();

    PredmetDto findById(Long id);

    PredmetDto create(PredmetRequest request);

    PredmetDto update(
            Long id,
            PredmetRequest request
    );

    List<PredmetDto> search(String pretraga);

    void delete(Long id);
}
