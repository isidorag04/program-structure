package com.fon.strukturastudijskihprograma.controller;

import com.fon.strukturastudijskihprograma.dto.ModulDto;
import com.fon.strukturastudijskihprograma.dto.ModulRequest;
import com.fon.strukturastudijskihprograma.service.ModulService;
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
import com.fon.strukturastudijskihprograma.dto.EspbPregledDto;

@RestController
@RequestMapping("/api/moduli")
public class ModulController {

    private final ModulService modulService;

    public ModulController(ModulService modulService) {
        this.modulService = modulService;
    }

    @GetMapping
    public List<ModulDto> findAll(
            @RequestParam(required = false) Long studijskiProgramId) {

        if (studijskiProgramId != null) {
            return modulService.findByStudijskiProgramId(
                    studijskiProgramId
            );
        }

        return modulService.findAll();
    }

    @GetMapping("/{id}/espb-pregled")
    public EspbPregledDto getEspbPregled(
            @PathVariable Long id) {

        return modulService.getEspbPregled(id);
    }

    @GetMapping("/{id}")
    public ModulDto findById(@PathVariable Long id) {
        return modulService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ModulDto create(
            @Valid @RequestBody ModulRequest request) {

        return modulService.create(request);
    }

    @PutMapping("/{id}")
    public ModulDto update(
            @PathVariable Long id,
            @Valid @RequestBody ModulRequest request) {

        return modulService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        modulService.delete(id);
    }
}
