package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaRequest;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.mapper.IzbornaPozicijaMapper;
import com.fon.strukturastudijskihprograma.model.IzbornaPozicija;
import com.fon.strukturastudijskihprograma.model.Modul;
import com.fon.strukturastudijskihprograma.repository.IzbornaPozicijaRepository;
import com.fon.strukturastudijskihprograma.repository.ModulRepository;
import com.fon.strukturastudijskihprograma.service.IzbornaPozicijaService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class IzbornaPozicijaServiceImpl
        implements IzbornaPozicijaService {

    private final IzbornaPozicijaRepository izbornaPozicijaRepository;

    private final ModulRepository modulRepository;

    private final IzbornaPozicijaMapper izbornaPozicijaMapper;

    public IzbornaPozicijaServiceImpl(
            IzbornaPozicijaRepository izbornaPozicijaRepository,
            ModulRepository modulRepository,
            IzbornaPozicijaMapper izbornaPozicijaMapper) {

        this.izbornaPozicijaRepository
                = izbornaPozicijaRepository;

        this.modulRepository = modulRepository;

        this.izbornaPozicijaMapper
                = izbornaPozicijaMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<IzbornaPozicijaDto> findAll() {

        return izbornaPozicijaRepository.findAll()
                .stream()
                .map(izbornaPozicijaMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<IzbornaPozicijaDto> findByModulId(
            Long modulId) {

        if (!modulRepository.existsById(modulId)) {
            throw new ResourceNotFoundException(
                    "Modul nije pronađen. ID: " + modulId
            );
        }

        return izbornaPozicijaRepository
                .findByModul_Id(modulId)
                .stream()
                .map(izbornaPozicijaMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public IzbornaPozicijaDto findById(Long id) {

        IzbornaPozicija izbornaPozicija
                = findIzbornaPozicijaById(id);

        return izbornaPozicijaMapper.toDto(
                izbornaPozicija
        );
    }

    @Override
    public IzbornaPozicijaDto create(
            IzbornaPozicijaRequest request) {

        String naziv = request.getNaziv().trim();
        Integer semestar = request.getSemestar();
        Long modulId = request.getModulId();

        provjeriDuplikat(
                naziv,
                semestar,
                modulId,
                null
        );

        Modul modul = findModulById(modulId);

        provjeriSemestar(modul, semestar);

        IzbornaPozicija izbornaPozicija
                = new IzbornaPozicija();

        izbornaPozicijaMapper.updateEntity(
                izbornaPozicija,
                request
        );

        izbornaPozicija.setModul(modul);

        IzbornaPozicija sacuvanaIzbornaPozicija
                = izbornaPozicijaRepository.save(
                        izbornaPozicija
                );

        return izbornaPozicijaMapper.toDto(
                sacuvanaIzbornaPozicija
        );
    }

    @Override
    public IzbornaPozicijaDto update(
            Long id,
            IzbornaPozicijaRequest request) {

        IzbornaPozicija izbornaPozicija
                = findIzbornaPozicijaById(id);

        String naziv = request.getNaziv().trim();
        Integer semestar = request.getSemestar();
        Long modulId = request.getModulId();

        provjeriDuplikat(
                naziv,
                semestar,
                modulId,
                id
        );

        Modul modul = findModulById(modulId);

        provjeriSemestar(modul, semestar);

        izbornaPozicijaMapper.updateEntity(
                izbornaPozicija,
                request
        );

        izbornaPozicija.setModul(modul);

        IzbornaPozicija izmijenjenaIzbornaPozicija
                = izbornaPozicijaRepository.save(
                        izbornaPozicija
                );

        return izbornaPozicijaMapper.toDto(
                izmijenjenaIzbornaPozicija
        );
    }

    @Override
    public void delete(Long id) {

        IzbornaPozicija izbornaPozicija
                = findIzbornaPozicijaById(id);

        izbornaPozicijaRepository.delete(
                izbornaPozicija
        );
    }

    private void provjeriDuplikat(
            String naziv,
            Integer semestar,
            Long modulId,
            Long trenutniId) {

        boolean postoji;

        if (trenutniId == null) {

            postoji = izbornaPozicijaRepository
                    .existsByNazivIgnoreCaseAndSemestarAndModul_Id(
                            naziv,
                            semestar,
                            modulId
                    );

        } else {

            postoji = izbornaPozicijaRepository
                    .existsByNazivIgnoreCaseAndSemestarAndModul_IdAndIdNot(
                            naziv,
                            semestar,
                            modulId,
                            trenutniId
                    );
        }

        if (postoji) {
            throw new BusinessException(
                    "Izborna pozicija sa nazivom '"
                    + naziv
                    + "' već postoji u ovom semestru "
                    + "izabranog modula."
            );
        }
    }

    private void provjeriSemestar(
            Modul modul,
            Integer semestar) {

        int brojSemestara
                = modul.getStudijskiProgram()
                        .getTrajanjeGodina() * 2;

        if (semestar > brojSemestara) {
            throw new BusinessException(
                    "Semestar ne može biti veći od broja "
                    + "semestara studijskog programa."
            );
        }
    }

    private IzbornaPozicija findIzbornaPozicijaById(
            Long id) {

        return izbornaPozicijaRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Izborna pozicija nije pronađena. ID: "
                        + id
                )
                );
    }

    private Modul findModulById(Long id) {

        return modulRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Modul nije pronađen. ID: " + id
                )
                );
    }
}
