package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaRequest;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.mapper.IzbornaStavkaMapper;
import com.fon.strukturastudijskihprograma.model.IzbornaPozicija;
import com.fon.strukturastudijskihprograma.model.IzbornaStavka;
import com.fon.strukturastudijskihprograma.model.Predmet;
import com.fon.strukturastudijskihprograma.repository.IzbornaPozicijaRepository;
import com.fon.strukturastudijskihprograma.repository.IzbornaStavkaRepository;
import com.fon.strukturastudijskihprograma.repository.ModulskiPredmetRepository;
import com.fon.strukturastudijskihprograma.repository.PredmetRepository;
import com.fon.strukturastudijskihprograma.service.IzbornaStavkaService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class IzbornaStavkaServiceImpl
        implements IzbornaStavkaService {

    private final IzbornaStavkaRepository izbornaStavkaRepository;

    private final IzbornaPozicijaRepository izbornaPozicijaRepository;

    private final PredmetRepository predmetRepository;

    private final ModulskiPredmetRepository modulskiPredmetRepository;

    private final IzbornaStavkaMapper izbornaStavkaMapper;

    public IzbornaStavkaServiceImpl(
            IzbornaStavkaRepository izbornaStavkaRepository,
            IzbornaPozicijaRepository izbornaPozicijaRepository,
            PredmetRepository predmetRepository,
            ModulskiPredmetRepository modulskiPredmetRepository,
            IzbornaStavkaMapper izbornaStavkaMapper) {

        this.izbornaStavkaRepository
                = izbornaStavkaRepository;

        this.izbornaPozicijaRepository
                = izbornaPozicijaRepository;

        this.predmetRepository = predmetRepository;

        this.modulskiPredmetRepository
                = modulskiPredmetRepository;

        this.izbornaStavkaMapper
                = izbornaStavkaMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<IzbornaStavkaDto> findAll() {

        return izbornaStavkaRepository.findAll()
                .stream()
                .map(izbornaStavkaMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<IzbornaStavkaDto>
            findByIzbornaPozicijaId(
                    Long izbornaPozicijaId) {

        if (!izbornaPozicijaRepository.existsById(
                izbornaPozicijaId)) {

            throw new ResourceNotFoundException(
                    "Izborna pozicija nije pronađena. ID: "
                    + izbornaPozicijaId
            );
        }

        return izbornaStavkaRepository
                .findByIzbornaPozicija_Id(
                        izbornaPozicijaId
                )
                .stream()
                .map(izbornaStavkaMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public IzbornaStavkaDto findById(Long id) {

        IzbornaStavka izbornaStavka
                = findIzbornaStavkaById(id);

        return izbornaStavkaMapper.toDto(
                izbornaStavka
        );
    }

    @Override
    public IzbornaStavkaDto create(
            IzbornaStavkaRequest request) {

        provjeriDuplikate(
                request.getIzbornaPozicijaId(),
                request.getPredmetId(),
                request.getRedniBroj(),
                null
        );

        IzbornaPozicija izbornaPozicija
                = findIzbornaPozicijaById(
                        request.getIzbornaPozicijaId()
                );

        Predmet predmet
                = findPredmetById(request.getPredmetId());

        provjeriJednakBrojEspb(
                request.getIzbornaPozicijaId(),
                predmet,
                null
        );

        provjeriPripadnostPredmeta(
                izbornaPozicija,
                predmet
        );

        IzbornaStavka izbornaStavka
                = new IzbornaStavka();

        izbornaStavkaMapper.updateEntity(
                izbornaStavka,
                request
        );

        izbornaStavka.setIzbornaPozicija(
                izbornaPozicija
        );

        izbornaStavka.setPredmet(predmet);

        IzbornaStavka sacuvanaIzbornaStavka
                = izbornaStavkaRepository.save(
                        izbornaStavka
                );

        return izbornaStavkaMapper.toDto(
                sacuvanaIzbornaStavka
        );
    }

    @Override
    public IzbornaStavkaDto update(
            Long id,
            IzbornaStavkaRequest request) {

        IzbornaStavka izbornaStavka
                = findIzbornaStavkaById(id);

        provjeriDuplikate(
                request.getIzbornaPozicijaId(),
                request.getPredmetId(),
                request.getRedniBroj(),
                id
        );

        IzbornaPozicija izbornaPozicija
                = findIzbornaPozicijaById(
                        request.getIzbornaPozicijaId()
                );

        Predmet predmet
                = findPredmetById(request.getPredmetId());

        provjeriJednakBrojEspb(
                request.getIzbornaPozicijaId(),
                predmet,
                id
        );

        provjeriPripadnostPredmeta(
                izbornaPozicija,
                predmet
        );

        izbornaStavkaMapper.updateEntity(
                izbornaStavka,
                request
        );

        izbornaStavka.setIzbornaPozicija(
                izbornaPozicija
        );

        izbornaStavka.setPredmet(predmet);

        IzbornaStavka izmijenjenaIzbornaStavka
                = izbornaStavkaRepository.save(
                        izbornaStavka
                );

        return izbornaStavkaMapper.toDto(
                izmijenjenaIzbornaStavka
        );
    }

    @Override
    public void delete(Long id) {

        IzbornaStavka izbornaStavka
                = findIzbornaStavkaById(id);

        izbornaStavkaRepository.delete(
                izbornaStavka
        );
    }

    private void provjeriDuplikate(
            Long izbornaPozicijaId,
            Long predmetId,
            Integer redniBroj,
            Long trenutniId) {

        boolean predmetPostoji;
        boolean redniBrojPostoji;

        if (trenutniId == null) {

            predmetPostoji = izbornaStavkaRepository
                    .existsByIzbornaPozicija_IdAndPredmet_Id(
                            izbornaPozicijaId,
                            predmetId
                    );

            redniBrojPostoji = izbornaStavkaRepository
                    .existsByIzbornaPozicija_IdAndRedniBroj(
                            izbornaPozicijaId,
                            redniBroj
                    );

        } else {

            predmetPostoji = izbornaStavkaRepository
                    .existsByIzbornaPozicija_IdAndPredmet_IdAndIdNot(
                            izbornaPozicijaId,
                            predmetId,
                            trenutniId
                    );

            redniBrojPostoji = izbornaStavkaRepository
                    .existsByIzbornaPozicija_IdAndRedniBrojAndIdNot(
                            izbornaPozicijaId,
                            redniBroj,
                            trenutniId
                    );
        }

        if (predmetPostoji) {
            throw new BusinessException(
                    "Ovaj predmet je već dodat kao stavka "
                    + "u izabranoj poziciji."
            );
        }

        if (redniBrojPostoji) {
            throw new BusinessException(
                    "Redni broj "
                    + redniBroj
                    + " već postoji u izabranoj poziciji."
            );
        }
    }

    private void provjeriPripadnostPredmeta(
            IzbornaPozicija izbornaPozicija,
            Predmet predmet) {

        Long modulId
                = izbornaPozicija.getModul().getId();

        Integer semestar
                = izbornaPozicija.getSemestar();

        boolean pripadaModuluISemestru
                = modulskiPredmetRepository
                        .existsByModul_IdAndPredmet_IdAndObavezanFalseAndSemestar(
                                modulId,
                                predmet.getId(),
                                semestar
                        );

        if (!pripadaModuluISemestru) {
            throw new BusinessException(
                    "Predmet mora biti izborni predmet "
                    + "izabranog modula i semestra."
            );
        }
    }

    private IzbornaStavka findIzbornaStavkaById(
            Long id) {

        return izbornaStavkaRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Izborna stavka nije pronađena. ID: "
                        + id
                )
                );
    }

    private void provjeriJednakBrojEspb(
            Long izbornaPozicijaId,
            Predmet noviPredmet,
            Long trenutnaStavkaId) {

        List<IzbornaStavka> postojeceStavke
                = izbornaStavkaRepository
                        .findByIzbornaPozicija_Id(
                                izbornaPozicijaId
                        );

        IzbornaStavka referentnaStavka
                = postojeceStavke.stream()
                        .filter(stavka
                                -> trenutnaStavkaId == null
                        || !stavka.getId()
                                .equals(trenutnaStavkaId)
                        )
                        .findFirst()
                        .orElse(null);

        if (referentnaStavka == null) {
            return;
        }

        Integer postojeciEspb
                = referentnaStavka
                        .getPredmet()
                        .getEspb();

        Integer noviEspb
                = noviPredmet.getEspb();

        if (!postojeciEspb.equals(noviEspb)) {
            throw new BusinessException(
                    "Svi predmeti unutar iste izborne pozicije "
                    + "moraju imati isti broj ESPB bodova. "
                    + "Očekivano: "
                    + postojeciEspb
                    + " ESPB."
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
