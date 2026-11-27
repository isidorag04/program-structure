package com.fon.strukturastudijskihprograma.controller;

import com.fon.strukturastudijskihprograma.dto.StudijskiProgramDto;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramRequest;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramStrukturaDto;
import com.fon.strukturastudijskihprograma.service.ExcelExportService;
import com.fon.strukturastudijskihprograma.service.StudijskiProgramService;
import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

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
@RequestMapping("/api/studijski-programi")
public class StudijskiProgramController {

    private final StudijskiProgramService studijskiProgramService;
    private final ExcelExportService excelExportService;

    public StudijskiProgramController(
            StudijskiProgramService studijskiProgramService,
            ExcelExportService excelExportService) {

        this.studijskiProgramService
                = studijskiProgramService;

        this.excelExportService
                = excelExportService;
    }

    @GetMapping
    public List<StudijskiProgramDto> findAll(
            @RequestParam(required = false) String pretraga) {

        if (pretraga != null && !pretraga.isBlank()) {
            return studijskiProgramService.search(pretraga);
        }

        return studijskiProgramService.findAll();
    }

    @GetMapping("/{id}")
    public StudijskiProgramDto findById(
            @PathVariable Long id) {

        return studijskiProgramService.findById(id);
    }

    @GetMapping("/{id}/struktura")
    public StudijskiProgramStrukturaDto getStruktura(
            @PathVariable Long id) {

        return studijskiProgramService.getStruktura(id);
    }

    @GetMapping("/{id}/excel")
    public ResponseEntity<byte[]> exportExcel(
            @PathVariable Long id) {

        byte[] excel
                = excelExportService.exportStudijskiProgram(id);

        String nazivFajla
                = "struktura-studijskog-programa-"
                + id
                + ".xlsx";

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\""
                        + nazivFajla
                        + "\""
                )
                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                        )
                )
                .body(excel);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudijskiProgramDto create(
            @Valid
            @RequestBody StudijskiProgramRequest request) {

        return studijskiProgramService.create(request);
    }

    @PutMapping("/{id}")
    public StudijskiProgramDto update(
            @PathVariable Long id,
            @Valid
            @RequestBody StudijskiProgramRequest request) {

        return studijskiProgramService.update(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        studijskiProgramService.delete(id);
    }
}
