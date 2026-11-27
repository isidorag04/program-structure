package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaRequest;
import java.util.List;

public interface IzbornaPozicijaService {

    List<IzbornaPozicijaDto> findAll();

    List<IzbornaPozicijaDto> findByModulId(
            Long modulId
    );

    IzbornaPozicijaDto findById(Long id);

    IzbornaPozicijaDto create(
            IzbornaPozicijaRequest request
    );

    IzbornaPozicijaDto update(
            Long id,
            IzbornaPozicijaRequest request
    );

    void delete(Long id);
}
