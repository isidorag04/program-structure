package com.fon.strukturastudijskihprograma.controller;

import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaRequest;
import com.fon.strukturastudijskihprograma.service.IzbornaPozicijaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/izborne-pozicije")
public class IzbornaPozicijaController {

    private final IzbornaPozicijaService izbornaPozicijaService;

    public IzbornaPozicijaController(
            IzbornaPozicijaService izbornaPozicijaService) {

        this.izbornaPozicijaService
                = izbornaPozicijaService;
    }

    @GetMapping
    public List<IzbornaPozicijaDto> findAll(
            @RequestParam(required = false) Long modulId) {

        if (modulId != null) {
            return izbornaPozicijaService
                    .findByModulId(modulId);
        }

        return izbornaPozicijaService.findAll();
    }

    @GetMapping("/{id}")
    public IzbornaPozicijaDto findById(
            @PathVariable Long id) {

        return izbornaPozicijaService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IzbornaPozicijaDto create(
            @Valid
            @RequestBody IzbornaPozicijaRequest request) {

        return izbornaPozicijaService.create(request);
    }

    @PutMapping("/{id}")
    public IzbornaPozicijaDto update(
            @PathVariable Long id,
            @Valid
            @RequestBody IzbornaPozicijaRequest request) {

        return izbornaPozicijaService.update(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        izbornaPozicijaService.delete(id);
    }
}
