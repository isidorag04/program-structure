package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.GodinaStrukturaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaStrukturaDto;
import com.fon.strukturastudijskihprograma.dto.ModulStrukturaDto;
import com.fon.strukturastudijskihprograma.dto.PredmetDto;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramDto;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramRequest;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramStrukturaDto;
import com.fon.strukturastudijskihprograma.enums.StepenStudija;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.mapper.PredmetMapper;
import com.fon.strukturastudijskihprograma.mapper.StudijskiProgramMapper;
import com.fon.strukturastudijskihprograma.model.IzbornaPozicija;
import com.fon.strukturastudijskihprograma.model.IzbornaStavka;
import com.fon.strukturastudijskihprograma.model.Modul;
import com.fon.strukturastudijskihprograma.model.ModulskiPredmet;
import com.fon.strukturastudijskihprograma.model.StudijskiProgram;
import com.fon.strukturastudijskihprograma.repository.IzbornaPozicijaRepository;
import com.fon.strukturastudijskihprograma.repository.IzbornaStavkaRepository;
import com.fon.strukturastudijskihprograma.repository.ModulRepository;
import com.fon.strukturastudijskihprograma.repository.ModulskiPredmetRepository;
import com.fon.strukturastudijskihprograma.repository.StudijskiProgramRepository;
import com.fon.strukturastudijskihprograma.service.StudijskiProgramService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudijskiProgramServiceImpl
        implements StudijskiProgramService {

    private final StudijskiProgramRepository
            studijskiProgramRepository;

    private final ModulRepository modulRepository;

    private final ModulskiPredmetRepository
            modulskiPredmetRepository;

    private final IzbornaPozicijaRepository
            izbornaPozicijaRepository;

    private final IzbornaStavkaRepository
            izbornaStavkaRepository;

    private final StudijskiProgramMapper
            studijskiProgramMapper;

    private final PredmetMapper predmetMapper;

    public StudijskiProgramServiceImpl(
            StudijskiProgramRepository studijskiProgramRepository,
            ModulRepository modulRepository,
            ModulskiPredmetRepository modulskiPredmetRepository,
            IzbornaPozicijaRepository izbornaPozicijaRepository,
            IzbornaStavkaRepository izbornaStavkaRepository,
            StudijskiProgramMapper studijskiProgramMapper,
            PredmetMapper predmetMapper) {

        this.studijskiProgramRepository =
                studijskiProgramRepository;

        this.modulRepository =
                modulRepository;

        this.modulskiPredmetRepository =
                modulskiPredmetRepository;

        this.izbornaPozicijaRepository =
                izbornaPozicijaRepository;

        this.izbornaStavkaRepository =
                izbornaStavkaRepository;

        this.studijskiProgramMapper =
                studijskiProgramMapper;

        this.predmetMapper =
                predmetMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudijskiProgramDto> findAll() {

        return studijskiProgramRepository.findAll()
                .stream()
                .map(studijskiProgramMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudijskiProgramDto findById(Long id) {

        StudijskiProgram studijskiProgram =
                findStudijskiProgramById(id);

        return studijskiProgramMapper.toDto(
                studijskiProgram
        );
    }

    @Override
    @Transactional(readOnly = true)
    public StudijskiProgramStrukturaDto getStruktura(
            Long id) {

        StudijskiProgram studijskiProgram =
                findStudijskiProgramById(id);

        StudijskiProgramStrukturaDto struktura =
                new StudijskiProgramStrukturaDto();

        struktura.setId(studijskiProgram.getId());
        struktura.setNaziv(studijskiProgram.getNaziv());
        struktura.setBrojGodina(
                studijskiProgram.getTrajanjeGodina()
        );
        struktura.setUkupnoEspb(
                studijskiProgram.getUkupnoEspb()
        );

        List<Modul> moduli =
                modulRepository.findByStudijskiProgram_Id(id);

        List<ModulStrukturaDto> moduliDto =
                new ArrayList<>();

        for (Modul modul : moduli) {

            ModulStrukturaDto modulDto =
                    napraviStrukturuModula(
                            modul,
                            studijskiProgram.getTrajanjeGodina()
                    );

            moduliDto.add(modulDto);
        }

        struktura.setModuli(moduliDto);

        return struktura;
    }

    private ModulStrukturaDto napraviStrukturuModula(
            Modul modul,
            Integer trajanjeGodina) {

        ModulStrukturaDto modulDto =
                new ModulStrukturaDto();

        modulDto.setId(modul.getId());
        modulDto.setNaziv(modul.getNaziv());

        List<ModulskiPredmet> modulskiPredmeti =
                modulskiPredmetRepository
                        .findByModul_Id(modul.getId());

        List<IzbornaPozicija> izbornePozicije =
                izbornaPozicijaRepository
                        .findByModul_Id(modul.getId());

        List<GodinaStrukturaDto> godine =
                new ArrayList<>();

        for (int brojGodine = 1;
                brojGodine <= trajanjeGodina;
                brojGodine++) {

            GodinaStrukturaDto godinaDto =
                    napraviStrukturuGodine(
                            brojGodine,
                            modulskiPredmeti,
                            izbornePozicije
                    );

            godine.add(godinaDto);
        }

        modulDto.setGodine(godine);

        return modulDto;
    }

    private GodinaStrukturaDto napraviStrukturuGodine(
            Integer godinaStudija,
            List<ModulskiPredmet> modulskiPredmeti,
            List<IzbornaPozicija> izbornePozicije) {

        GodinaStrukturaDto godinaDto =
                new GodinaStrukturaDto();

        godinaDto.setGodinaStudija(godinaStudija);

        List<PredmetDto> obavezniPredmeti =
                modulskiPredmeti.stream()
                        .filter(modulskiPredmet ->
                                Boolean.TRUE.equals(
                                        modulskiPredmet.getObavezan()
                                )
                        )
                        .filter(modulskiPredmet ->
                                godinaStudija.equals(
                                        modulskiPredmet
                                                .getGodinaStudija()
                                )
                        )
                        .sorted(
                                Comparator.comparing(
                                        ModulskiPredmet::getSemestar
                                ).thenComparing(
                                        modulskiPredmet ->
                                                modulskiPredmet
                                                        .getPredmet()
                                                        .getNaziv()
                                )
                        )
                        .map(ModulskiPredmet::getPredmet)
                        .map(predmetMapper::toDto)
                        .toList();

        godinaDto.setObavezniPredmeti(
                obavezniPredmeti
        );

        List<IzbornaPozicijaStrukturaDto>
                izbornePozicijeDto =
                izbornePozicije.stream()
                        .filter(izbornaPozicija ->
                                godinaStudija.equals(
                                        odrediGodinu(
                                                izbornaPozicija
                                                        .getSemestar()
                                        )
                                )
                        )
                        .sorted(
                                Comparator.comparing(
                                        IzbornaPozicija::getSemestar
                                ).thenComparing(
                                        IzbornaPozicija::getNaziv
                                )
                        )
                        .map(this::napraviIzbornuPozicijuDto)
                        .toList();

        godinaDto.setIzbornePozicije(
                izbornePozicijeDto
        );

        return godinaDto;
    }

    private IzbornaPozicijaStrukturaDto
            napraviIzbornuPozicijuDto(
                    IzbornaPozicija izbornaPozicija) {

        IzbornaPozicijaStrukturaDto pozicijaDto =
                new IzbornaPozicijaStrukturaDto();

        pozicijaDto.setId(izbornaPozicija.getId());
        pozicijaDto.setNaziv(
                izbornaPozicija.getNaziv()
        );
        pozicijaDto.setSemestar(
                izbornaPozicija.getSemestar()
        );
        pozicijaDto.setBrojKojiSeBira(
                izbornaPozicija.getBrojKojiSeBira()
        );

        List<IzbornaStavka> stavke =
                izbornaStavkaRepository
                        .findByIzbornaPozicija_Id(
                                izbornaPozicija.getId()
                        );

        List<PredmetDto> ponudjeniPredmeti =
                stavke.stream()
                        .sorted(
                                Comparator.comparing(
                                        IzbornaStavka::getRedniBroj
                                )
                        )
                        .map(IzbornaStavka::getPredmet)
                        .map(predmetMapper::toDto)
                        .toList();

        pozicijaDto.setPonudjeniPredmeti(
                ponudjeniPredmeti
        );

        return pozicijaDto;
    }

    private Integer odrediGodinu(Integer semestar) {

        return (semestar + 1) / 2;
    }

    @Override
    public StudijskiProgramDto create(
            StudijskiProgramRequest request) {

        String naziv = request.getNaziv().trim();

        if (studijskiProgramRepository
                .existsByNazivIgnoreCase(naziv)) {

            throw new BusinessException(
                    "Studijski program sa nazivom '"
                    + naziv
                    + "' već postoji."
            );
        }

        provjeriTrajanjeIStepen(request);
        provjeriEspb(request);

        StudijskiProgram studijskiProgram =
                new StudijskiProgram();

        studijskiProgramMapper.updateEntity(
                studijskiProgram,
                request
        );

        StudijskiProgram sacuvaniProgram =
                studijskiProgramRepository.save(
                        studijskiProgram
                );

        return studijskiProgramMapper.toDto(
                sacuvaniProgram
        );
    }

    @Override
    public StudijskiProgramDto update(
            Long id,
            StudijskiProgramRequest request) {

        StudijskiProgram studijskiProgram =
                findStudijskiProgramById(id);

        String naziv = request.getNaziv().trim();

        if (studijskiProgramRepository
                .existsByNazivIgnoreCaseAndIdNot(
                        naziv,
                        id
                )) {

            throw new BusinessException(
                    "Studijski program sa nazivom '"
                    + naziv
                    + "' već postoji."
            );
        }

        provjeriTrajanjeIStepen(request);
        provjeriEspb(request);

        studijskiProgramMapper.updateEntity(
                studijskiProgram,
                request
        );

        StudijskiProgram izmijenjeniProgram =
                studijskiProgramRepository.save(
                        studijskiProgram
                );

        return studijskiProgramMapper.toDto(
                izmijenjeniProgram
        );
    }

    @Override
    public void delete(Long id) {

        StudijskiProgram studijskiProgram =
                findStudijskiProgramById(id);

        studijskiProgramRepository.delete(
                studijskiProgram
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudijskiProgramDto> search(
            String pretraga) {

        if (pretraga == null || pretraga.isBlank()) {
            return findAll();
        }

        String tekst = pretraga.trim();

        return studijskiProgramRepository
                .findByNazivContainingIgnoreCase(tekst)
                .stream()
                .map(studijskiProgramMapper::toDto)
                .toList();
    }

    private void provjeriTrajanjeIStepen(
            StudijskiProgramRequest request) {

        StepenStudija stepen =
                request.getStepenStudija();

        Integer trajanje =
                request.getTrajanjeGodina();

        if (stepen == StepenStudija.OSNOVNE
                && trajanje != 3
                && trajanje != 4) {

            throw new BusinessException(
                    "Osnovne studije moraju trajati "
                    + "tri ili četiri godine."
            );
        }

        if (stepen == StepenStudija.MASTER
                && trajanje != 1
                && trajanje != 2) {

            throw new BusinessException(
                    "Master studije moraju trajati "
                    + "jednu ili dvije godine."
            );
        }

        if (stepen == StepenStudija.DOKTORSKE
                && trajanje != 3) {

            throw new BusinessException(
                    "Doktorske studije moraju trajati "
                    + "tri godine."
            );
        }
    }

    private void provjeriEspb(
            StudijskiProgramRequest request) {

        int ocekivaniEspb =
                request.getTrajanjeGodina() * 60;

        if (request.getUkupnoEspb()
                != ocekivaniEspb) {

            throw new BusinessException(
                    "Ukupan broj ESPB bodova mora biti "
                    + ocekivaniEspb
                    + " za program koji traje "
                    + request.getTrajanjeGodina()
                    + " godina."
            );
        }
    }

    private StudijskiProgram
            findStudijskiProgramById(Long id) {

        return studijskiProgramRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Studijski program nije pronađen. ID: "
                                + id
                        )
                );
    }
}