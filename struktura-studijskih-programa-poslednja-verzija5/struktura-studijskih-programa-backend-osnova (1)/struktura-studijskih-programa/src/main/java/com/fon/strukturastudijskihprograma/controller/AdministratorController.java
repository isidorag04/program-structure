package com.fon.strukturastudijskihprograma.controller;

import com.fon.strukturastudijskihprograma.dto.AdministratorDto;
import com.fon.strukturastudijskihprograma.dto.AdministratorRequest;
import com.fon.strukturastudijskihprograma.service.AdministratorService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import com.fon.strukturastudijskihprograma.dto.LoginRequest;
import com.fon.strukturastudijskihprograma.dto.LoginResponse;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/administratori")
public class AdministratorController {

    private final AdministratorService administratorService;

    public AdministratorController(
            AdministratorService administratorService) {

        this.administratorService = administratorService;
    }

    @GetMapping
    public List<AdministratorDto> findAll() {

        return administratorService.findAll();
    }

    @GetMapping("/{id}")
    public AdministratorDto findById(
            @PathVariable Long id) {

        return administratorService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdministratorDto create(
            @Valid @RequestBody AdministratorRequest request) {

        return administratorService.create(request);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request) {

        return administratorService.login(request);
    }

    @PutMapping("/{id}")
    public AdministratorDto update(
            @PathVariable Long id,
            @Valid @RequestBody AdministratorRequest request) {

        return administratorService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        administratorService.delete(id);
    }
}
