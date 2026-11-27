package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.PredmetDto;
import com.fon.strukturastudijskihprograma.dto.PredmetRequest;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.mapper.PredmetMapper;
import com.fon.strukturastudijskihprograma.model.Predmet;
import com.fon.strukturastudijskihprograma.repository.PredmetRepository;
import com.fon.strukturastudijskihprograma.service.PredmetService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PredmetServiceImpl implements PredmetService {

    private final PredmetRepository predmetRepository;
    private final PredmetMapper predmetMapper;

    public PredmetServiceImpl(
            PredmetRepository predmetRepository,
            PredmetMapper predmetMapper) {

        this.predmetRepository = predmetRepository;
        this.predmetMapper = predmetMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PredmetDto> findAll() {

        return predmetRepository.findAll()
                .stream()
                .map(predmetMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PredmetDto findById(Long id) {

        Predmet predmet = findPredmetById(id);

        return predmetMapper.toDto(predmet);
    }

    @Override
    public PredmetDto create(PredmetRequest request) {

        String sifra = request.getSifra().trim();

        if (predmetRepository.existsBySifra(sifra)) {
            throw new BusinessException(
                    "Predmet sa šifrom '" + sifra + "' već postoji."
            );
        }

        Predmet predmet = new Predmet();

        predmetMapper.updateEntity(predmet, request);

        Predmet sacuvaniPredmet
                = predmetRepository.save(predmet);

        return predmetMapper.toDto(sacuvaniPredmet);
    }

    @Override
    public PredmetDto update(
            Long id,
            PredmetRequest request) {

        Predmet predmet = findPredmetById(id);

        String sifra = request.getSifra().trim();

        if (predmetRepository.existsBySifraAndIdNot(sifra, id)) {
            throw new BusinessException(
                    "Predmet sa šifrom '" + sifra + "' već postoji."
            );
        }

        predmetMapper.updateEntity(predmet, request);

        Predmet izmijenjeniPredmet
                = predmetRepository.save(predmet);

        return predmetMapper.toDto(izmijenjeniPredmet);
    }

    @Override
    public void delete(Long id) {

        Predmet predmet = findPredmetById(id);

        predmetRepository.delete(predmet);
    }

    private Predmet findPredmetById(Long id) {

        return predmetRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Predmet nije pronađen. ID: " + id
                )
                );
    }

    @Override
    @Transactional(readOnly = true)
    public List<PredmetDto> search(String pretraga) {

        if (pretraga == null || pretraga.isBlank()) {
            return findAll();
        }

        String tekst = pretraga.trim();

        return predmetRepository
                .findByNazivContainingIgnoreCaseOrSifraContainingIgnoreCase(
                        tekst,
                        tekst
                )
                .stream()
                .map(predmetMapper::toDto)
                .toList();
    }
    
}
