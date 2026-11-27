package com.fon.strukturastudijskihprograma.controller;

import com.fon.strukturastudijskihprograma.dto.ZajednickiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.request.ZajednickiPredmetRequest;
import com.fon.strukturastudijskihprograma.service.ZajednickiPredmetService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/zajednicki-predmeti")
public class ZajednickiPredmetController {

    private final ZajednickiPredmetService zajednickiPredmetService;

    public ZajednickiPredmetController(
            ZajednickiPredmetService zajednickiPredmetService) {
        this.zajednickiPredmetService = zajednickiPredmetService;
    }

    @GetMapping
    public ResponseEntity<List<ZajednickiPredmetDto>> findAll() {
        return ResponseEntity.ok(
                zajednickiPredmetService.findAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZajednickiPredmetDto> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                zajednickiPredmetService.findById(id)
        );
    }

    @PostMapping
    public ResponseEntity<ZajednickiPredmetDto> create(
            @RequestBody ZajednickiPredmetRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(zajednickiPredmetService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ZajednickiPredmetDto> update(
            @PathVariable Long id,
            @RequestBody ZajednickiPredmetRequest request) {

        return ResponseEntity.ok(
                zajednickiPredmetService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        zajednickiPredmetService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
