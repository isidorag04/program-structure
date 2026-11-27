package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.ModulskiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.ModulskiPredmetRequest;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.mapper.ModulskiPredmetMapper;
import com.fon.strukturastudijskihprograma.model.Modul;
import com.fon.strukturastudijskihprograma.model.ModulskiPredmet;
import com.fon.strukturastudijskihprograma.model.Predmet;
import com.fon.strukturastudijskihprograma.repository.ModulRepository;
import com.fon.strukturastudijskihprograma.repository.ModulskiPredmetRepository;
import com.fon.strukturastudijskihprograma.repository.PredmetRepository;
import com.fon.strukturastudijskihprograma.service.ModulskiPredmetService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ModulskiPredmetServiceImpl
        implements ModulskiPredmetService {

    private final ModulskiPredmetRepository modulskiPredmetRepository;

    private final ModulRepository modulRepository;
    private final PredmetRepository predmetRepository;
    private final ModulskiPredmetMapper modulskiPredmetMapper;

    public ModulskiPredmetServiceImpl(
            ModulskiPredmetRepository modulskiPredmetRepository,
            ModulRepository modulRepository,
            PredmetRepository predmetRepository,
            ModulskiPredmetMapper modulskiPredmetMapper) {

        this.modulskiPredmetRepository
                = modulskiPredmetRepository;
        this.modulRepository = modulRepository;
        this.predmetRepository = predmetRepository;
        this.modulskiPredmetMapper
                = modulskiPredmetMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModulskiPredmetDto> findAll() {

        return modulskiPredmetRepository.findAll()
                .stream()
                .map(modulskiPredmetMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ModulskiPredmetDto findById(Long id) {

        ModulskiPredmet modulskiPredmet
                = findModulskiPredmetById(id);

        return modulskiPredmetMapper.toDto(
                modulskiPredmet
        );
    }

    @Override
    public ModulskiPredmetDto create(
            ModulskiPredmetRequest request) {

        provjeriDuplikat(
                request.getModulId(),
                request.getPredmetId(),
                null
        );

        Modul modul
                = findModulById(request.getModulId());

        Predmet predmet
                = findPredmetById(request.getPredmetId());

        provjeriGodinuISemestar(
                modul,
                request.getGodinaStudija(),
                request.getSemestar()
        );

        ModulskiPredmet modulskiPredmet
                = new ModulskiPredmet();

        modulskiPredmetMapper.updateEntity(
                modulskiPredmet,
                request
        );

        modulskiPredmet.setModul(modul);
        modulskiPredmet.setPredmet(predmet);

        ModulskiPredmet sacuvaniModulskiPredmet
                = modulskiPredmetRepository.save(
                        modulskiPredmet
                );

        return modulskiPredmetMapper.toDto(
                sacuvaniModulskiPredmet
        );
    }

    @Override
    public ModulskiPredmetDto update(
            Long id,
            ModulskiPredmetRequest request) {

        ModulskiPredmet modulskiPredmet
                = findModulskiPredmetById(id);

        provjeriDuplikat(
                request.getModulId(),
                request.getPredmetId(),
                id
        );

        Modul modul
                = findModulById(request.getModulId());

        Predmet predmet
                = findPredmetById(request.getPredmetId());

        provjeriGodinuISemestar(
                modul,
                request.getGodinaStudija(),
                request.getSemestar()
        );

        modulskiPredmetMapper.updateEntity(
                modulskiPredmet,
                request
        );

        modulskiPredmet.setModul(modul);
        modulskiPredmet.setPredmet(predmet);

        ModulskiPredmet izmijenjeniModulskiPredmet
                = modulskiPredmetRepository.save(
                        modulskiPredmet
                );

        return modulskiPredmetMapper.toDto(
                izmijenjeniModulskiPredmet
        );
    }

    @Override
    public void delete(Long id) {

        ModulskiPredmet modulskiPredmet
                = findModulskiPredmetById(id);

        modulskiPredmetRepository.delete(
                modulskiPredmet
        );
    }

    private void provjeriDuplikat(
            Long modulId,
            Long predmetId,
            Long trenutniId) {

        boolean postoji;

        if (trenutniId == null) {
            postoji = modulskiPredmetRepository
                    .existsByModul_IdAndPredmet_Id(
                            modulId,
                            predmetId
                    );
        } else {
            postoji = modulskiPredmetRepository
                    .existsByModul_IdAndPredmet_IdAndIdNot(
                            modulId,
                            predmetId,
                            trenutniId
                    );
        }

        if (postoji) {
            throw new BusinessException(
                    "Ovaj predmet je već dodat u izabrani modul."
            );
        }
    }

    private void provjeriGodinuISemestar(
            Modul modul,
            Integer godinaStudija,
            Integer semestar) {

        Integer trajanjePrograma
                = modul.getStudijskiProgram()
                        .getTrajanjeGodina();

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

    private ModulskiPredmet findModulskiPredmetById(
            Long id) {

        return modulskiPredmetRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Modulski predmet nije pronađen. ID: "
                        + id
                )
                );
    }

    private Modul findModulById(Long id) {

        return modulRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Modul nije pronađen. ID: "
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
