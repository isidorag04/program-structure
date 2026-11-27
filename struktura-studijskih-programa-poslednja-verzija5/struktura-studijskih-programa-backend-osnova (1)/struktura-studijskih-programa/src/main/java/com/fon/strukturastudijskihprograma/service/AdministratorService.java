package com.fon.strukturastudijskihprograma.service;

import com.fon.strukturastudijskihprograma.dto.LoginRequest;
import com.fon.strukturastudijskihprograma.dto.LoginResponse;
import com.fon.strukturastudijskihprograma.dto.AdministratorDto;
import com.fon.strukturastudijskihprograma.dto.AdministratorRequest;
import java.util.List;

public interface AdministratorService {

    List<AdministratorDto> findAll();

    AdministratorDto findById(Long id);

    AdministratorDto create(AdministratorRequest request);

    AdministratorDto update(
            Long id,
            AdministratorRequest request
    );

    void delete(Long id);

    LoginResponse login(LoginRequest request);
}
