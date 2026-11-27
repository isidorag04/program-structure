package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.ModulskiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.ModulskiPredmetRequest;
import java.util.List;

public interface ModulskiPredmetService {

    List<ModulskiPredmetDto> findAll();

    ModulskiPredmetDto findById(Long id);

    ModulskiPredmetDto create(
            ModulskiPredmetRequest request
    );

    ModulskiPredmetDto update(
            Long id,
            ModulskiPredmetRequest request
    );

    void delete(Long id);
}
