package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.StudijskiProgramDto;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramRequest;
import java.util.List;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramStrukturaDto;

public interface StudijskiProgramService {

    List<StudijskiProgramDto> findAll();

    StudijskiProgramDto findById(Long id);
    
    StudijskiProgramStrukturaDto getStruktura(Long id);

    StudijskiProgramDto create(
            StudijskiProgramRequest request
    );

    StudijskiProgramDto update(
            Long id,
            StudijskiProgramRequest request
    );

    void delete(Long id);

    List<StudijskiProgramDto> search(String pretraga);

}
