package com.fon.strukturastudijskihprograma.controller;

import com.fon.strukturastudijskihprograma.dto.PredmetDto;
import com.fon.strukturastudijskihprograma.dto.PredmetRequest;
import com.fon.strukturastudijskihprograma.service.PredmetService;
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
@RequestMapping("/api/predmeti")
public class PredmetController {

    private final PredmetService predmetService;

    public PredmetController(PredmetService predmetService) {
        this.predmetService = predmetService;
    }

    @GetMapping
    public List<PredmetDto> findAll(
            @RequestParam(required = false) String pretraga) {

        if (pretraga != null && !pretraga.isBlank()) {
            return predmetService.search(pretraga);
        }

        return predmetService.findAll();
    }

    @GetMapping("/{id}")
    public PredmetDto findById(@PathVariable Long id) {
        return predmetService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PredmetDto create(
            @Valid @RequestBody PredmetRequest request) {

        return predmetService.create(request);
    }

    @PutMapping("/{id}")
    public PredmetDto update(
            @PathVariable Long id,
            @Valid @RequestBody PredmetRequest request) {

        return predmetService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        predmetService.delete(id);
    }
}
