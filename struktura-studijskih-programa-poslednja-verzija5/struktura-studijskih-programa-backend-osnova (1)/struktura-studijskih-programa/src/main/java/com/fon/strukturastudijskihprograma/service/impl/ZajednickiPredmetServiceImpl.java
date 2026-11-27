package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.ZajednickiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.request.ZajednickiPredmetRequest;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.mapper.ZajednickiPredmetMapper;
import com.fon.strukturastudijskihprograma.model.Predmet;
import com.fon.strukturastudijskihprograma.model.StudijskiProgram;
import com.fon.strukturastudijskihprograma.model.ZajednickiPredmet;
import com.fon.strukturastudijskihprograma.repository.PredmetRepository;
import com.fon.strukturastudijskihprograma.repository.StudijskiProgramRepository;
import com.fon.strukturastudijskihprograma.repository.ZajednickiPredmetRepository;
import com.fon.strukturastudijskihprograma.service.ZajednickiPredmetService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ZajednickiPredmetServiceImpl
        implements ZajednickiPredmetService {

    private final ZajednickiPredmetRepository zajednickiPredmetRepository;
    private final StudijskiProgramRepository studijskiProgramRepository;
    private final PredmetRepository predmetRepository;
    private final ZajednickiPredmetMapper zajednickiPredmetMapper;

    public ZajednickiPredmetServiceImpl(
            ZajednickiPredmetRepository zajednickiPredmetRepository,
            StudijskiProgramRepository studijskiProgramRepository,
            PredmetRepository predmetRepository,
            ZajednickiPredmetMapper zajednickiPredmetMapper) {

        this.zajednickiPredmetRepository = zajednickiPredmetRepository;
        this.studijskiProgramRepository = studijskiProgramRepository;
        this.predmetRepository = predmetRepository;
        this.zajednickiPredmetMapper = zajednickiPredmetMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ZajednickiPredmetDto> findAll() {

        return zajednickiPredmetRepository.findAll()
                .stream()
                .map(zajednickiPredmetMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ZajednickiPredmetDto findById(Long id) {

        ZajednickiPredmet zajednickiPredmet
                = findZajednickiPredmetById(id);

        return zajednickiPredmetMapper.toDto(
                zajednickiPredmet
        );
    }

    @Override
    public ZajednickiPredmetDto create(
            ZajednickiPredmetRequest request) {

        provjeriDuplikat(
                request.getStudijskiProgramId(),
                request.getPredmetId(),
                null
        );

        StudijskiProgram studijskiProgram
                = findStudijskiProgramById(
                        request.getStudijskiProgramId()
                );

        Predmet predmet
                = findPredmetById(
                        request.getPredmetId()
                );

        provjeriGodinuISemestar(
                studijskiProgram,
                request.getGodinaStudija(),
                request.getSemestar()
        );

        ZajednickiPredmet zajednickiPredmet
                = new ZajednickiPredmet();

        zajednickiPredmetMapper.updateEntity(
                zajednickiPredmet,
                request
        );

        zajednickiPredmet.setStudijskiProgram(
                studijskiProgram
        );

        zajednickiPredmet.setPredmet(
                predmet
        );

        ZajednickiPredmet sacuvaniZajednickiPredmet
                = zajednickiPredmetRepository.save(
                        zajednickiPredmet
                );

        return zajednickiPredmetMapper.toDto(
                sacuvaniZajednickiPredmet
        );
    }

    @Override
    public ZajednickiPredmetDto update(
            Long id,
            ZajednickiPredmetRequest request) {

        ZajednickiPredmet zajednickiPredmet
                = findZajednickiPredmetById(id);

        provjeriDuplikat(
                request.getStudijskiProgramId(),
                request.getPredmetId(),
                id
        );

        StudijskiProgram studijskiProgram
                = findStudijskiProgramById(
                        request.getStudijskiProgramId()
                );

        Predmet predmet
                = findPredmetById(
                        request.getPredmetId()
                );

        provjeriGodinuISemestar(
                studijskiProgram,
                request.getGodinaStudija(),
                request.getSemestar()
        );

        zajednickiPredmetMapper.updateEntity(
                zajednickiPredmet,
                request
        );

        zajednickiPredmet.setStudijskiProgram(
                studijskiProgram
        );

        zajednickiPredmet.setPredmet(
                predmet
        );

        ZajednickiPredmet izmijenjeniZajednickiPredmet
                = zajednickiPredmetRepository.save(
                        zajednickiPredmet
                );

        return zajednickiPredmetMapper.toDto(
                izmijenjeniZajednickiPredmet
        );
    }

    @Override
    public void delete(Long id) {

        ZajednickiPredmet zajednickiPredmet
                = findZajednickiPredmetById(id);

        zajednickiPredmetRepository.delete(
                zajednickiPredmet
        );
    }

    private void provjeriDuplikat(
            Long studijskiProgramId,
            Long predmetId,
            Long trenutniId) {

        boolean postoji;

        if (trenutniId == null) {

            postoji = zajednickiPredmetRepository
                    .existsByStudijskiProgram_IdAndPredmet_Id(
                            studijskiProgramId,
                            predmetId
                    );

        } else {

            postoji = zajednickiPredmetRepository
                    .existsByStudijskiProgram_IdAndPredmet_IdAndIdNot(
                            studijskiProgramId,
                            predmetId,
                            trenutniId
                    );
        }

        if (postoji) {

            throw new BusinessException(
                    "Ovaj predmet je već dodat u zajednički dio studijskog programa."
            );
        }
    }

    private void provjeriGodinuISemestar(
            StudijskiProgram studijskiProgram,
            Integer godinaStudija,
            Integer semestar) {

        Integer trajanjePrograma
                = studijskiProgram.getTrajanjeGodina();

        if (godinaStudija > trajanjePrograma) {

            throw new BusinessException(
                    "Godina studija ne može biti veća od trajanja studijskog programa."
            );
        }

        int prviSemestar
                = godinaStudija * 2 - 1;

        int drugiSemestar
                = godinaStudija * 2;

        if (semestar != prviSemestar
                && semestar != drugiSemestar) {

            throw new BusinessException(
                    "Semestar ne odgovara izabranoj godini studija."
            );
        }
    }

    private ZajednickiPredmet findZajednickiPredmetById(
            Long id) {

        return zajednickiPredmetRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Zajednički predmet nije pronađen. ID: "
                        + id
                )
                );
    }

    private StudijskiProgram findStudijskiProgramById(
            Long id) {

        return studijskiProgramRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Studijski program nije pronađen. ID: "
                        + id
                )
                );
    }

    private Predmet findPredmetById(Long id) {

        return predmetRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Predmet nije pronađen. ID: "
                        + id
                )
                );
    }
}
