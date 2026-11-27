package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.EspbPregledDto;
import com.fon.strukturastudijskihprograma.dto.ModulDto;
import com.fon.strukturastudijskihprograma.dto.ModulRequest;
import java.util.List;

public interface ModulService {

    List<ModulDto> findAll();

    List<ModulDto> findByStudijskiProgramId(
            Long studijskiProgramId
    );

    ModulDto findById(Long id);

    ModulDto create(ModulRequest request);

    ModulDto update(
            Long id,
            ModulRequest request
    );

    void delete(Long id);
    
    EspbPregledDto getEspbPregled(Long modulId);
}
