package com.fon.strukturastudijskihprograma.controller;

import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaRequest;
import com.fon.strukturastudijskihprograma.service.IzbornaStavkaService;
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
@RequestMapping("/api/izborne-stavke")
public class IzbornaStavkaController {

    private final IzbornaStavkaService izbornaStavkaService;

    public IzbornaStavkaController(
            IzbornaStavkaService izbornaStavkaService) {

        this.izbornaStavkaService
                = izbornaStavkaService;
    }

    @GetMapping
    public List<IzbornaStavkaDto> findAll(
            @RequestParam(required = false) Long izbornaPozicijaId) {

        if (izbornaPozicijaId != null) {
            return izbornaStavkaService
                    .findByIzbornaPozicijaId(
                            izbornaPozicijaId
                    );
        }

        return izbornaStavkaService.findAll();
    }

    @GetMapping("/{id}")
    public IzbornaStavkaDto findById(
            @PathVariable Long id) {

        return izbornaStavkaService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IzbornaStavkaDto create(
            @Valid
            @RequestBody IzbornaStavkaRequest request) {

        return izbornaStavkaService.create(request);
    }

    @PutMapping("/{id}")
    public IzbornaStavkaDto update(
            @PathVariable Long id,
            @Valid
            @RequestBody IzbornaStavkaRequest request) {

        return izbornaStavkaService.update(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        izbornaStavkaService.delete(id);
    }
}
