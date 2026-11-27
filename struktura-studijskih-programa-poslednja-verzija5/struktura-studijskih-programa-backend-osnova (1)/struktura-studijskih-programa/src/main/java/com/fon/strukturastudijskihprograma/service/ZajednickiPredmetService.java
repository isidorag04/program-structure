package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.ZajednickiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.request.ZajednickiPredmetRequest;
import java.util.List;

public interface ZajednickiPredmetService {

    List<ZajednickiPredmetDto> findAll();

    ZajednickiPredmetDto findById(Long id);

    ZajednickiPredmetDto create(
            ZajednickiPredmetRequest request
    );

    ZajednickiPredmetDto update(
            Long id,
            ZajednickiPredmetRequest request
    );

    void delete(Long id);
}
