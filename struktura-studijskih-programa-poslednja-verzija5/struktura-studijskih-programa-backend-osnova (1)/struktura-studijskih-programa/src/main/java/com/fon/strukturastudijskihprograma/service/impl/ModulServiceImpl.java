package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.EspbPoGodiniDto;
import com.fon.strukturastudijskihprograma.dto.EspbPregledDto;
import com.fon.strukturastudijskihprograma.dto.ModulDto;
import com.fon.strukturastudijskihprograma.dto.ModulRequest;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.mapper.ModulMapper;
import com.fon.strukturastudijskihprograma.model.IzbornaPozicija;
import com.fon.strukturastudijskihprograma.model.IzbornaStavka;
import com.fon.strukturastudijskihprograma.model.Modul;
import com.fon.strukturastudijskihprograma.model.ModulskiPredmet;
import com.fon.strukturastudijskihprograma.model.StudijskiProgram;
import com.fon.strukturastudijskihprograma.model.ZajednickiPredmet;
import com.fon.strukturastudijskihprograma.repository.IzbornaPozicijaRepository;
import com.fon.strukturastudijskihprograma.repository.IzbornaStavkaRepository;
import com.fon.strukturastudijskihprograma.repository.ModulRepository;
import com.fon.strukturastudijskihprograma.repository.ModulskiPredmetRepository;
import com.fon.strukturastudijskihprograma.repository.StudijskiProgramRepository;
import com.fon.strukturastudijskihprograma.repository.ZajednickiPredmetRepository;
import com.fon.strukturastudijskihprograma.service.ModulService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ModulServiceImpl implements ModulService {

    private final ModulRepository modulRepository;

    private final StudijskiProgramRepository studijskiProgramRepository;

    private final ModulskiPredmetRepository modulskiPredmetRepository;

    private final ZajednickiPredmetRepository zajednickiPredmetRepository;

    private final IzbornaPozicijaRepository izbornaPozicijaRepository;

    private final IzbornaStavkaRepository izbornaStavkaRepository;

    private final ModulMapper modulMapper;

    public ModulServiceImpl(
            ModulRepository modulRepository,
            StudijskiProgramRepository studijskiProgramRepository,
            ModulskiPredmetRepository modulskiPredmetRepository,
            ZajednickiPredmetRepository zajednickiPredmetRepository,
            IzbornaPozicijaRepository izbornaPozicijaRepository,
            IzbornaStavkaRepository izbornaStavkaRepository,
            ModulMapper modulMapper) {

        this.modulRepository = modulRepository;

        this.studijskiProgramRepository
                = studijskiProgramRepository;

        this.modulskiPredmetRepository
                = modulskiPredmetRepository;

        this.zajednickiPredmetRepository
                = zajednickiPredmetRepository;

        this.izbornaPozicijaRepository
                = izbornaPozicijaRepository;

        this.izbornaStavkaRepository
                = izbornaStavkaRepository;

        this.modulMapper = modulMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModulDto> findAll() {

        return modulRepository.findAll()
                .stream()
                .map(modulMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModulDto> findByStudijskiProgramId(
            Long studijskiProgramId) {

        if (!studijskiProgramRepository.existsById(
                studijskiProgramId)) {

            throw new ResourceNotFoundException(
                    "Studijski program nije pronađen. ID: "
                    + studijskiProgramId
            );
        }

        return modulRepository
                .findByStudijskiProgram_Id(
                        studijskiProgramId
                )
                .stream()
                .map(modulMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ModulDto findById(Long id) {

        Modul modul = findModulById(id);

        return modulMapper.toDto(modul);
    }

    @Override
    public ModulDto create(ModulRequest request) {

        String naziv = request.getNaziv().trim();

        Long studijskiProgramId
                = request.getStudijskiProgramId();

        provjeriDuplikat(
                naziv,
                studijskiProgramId,
                null
        );

        StudijskiProgram studijskiProgram
                = findStudijskiProgramById(
                        studijskiProgramId
                );

        Modul modul = new Modul();

        modulMapper.updateEntity(
                modul,
                request
        );

        modul.setStudijskiProgram(
                studijskiProgram
        );

        Modul sacuvaniModul
                = modulRepository.save(modul);

        return modulMapper.toDto(
                sacuvaniModul
        );
    }

    @Override
    public ModulDto update(
            Long id,
            ModulRequest request) {

        Modul modul = findModulById(id);

        String naziv = request.getNaziv().trim();

        Long studijskiProgramId
                = request.getStudijskiProgramId();

        provjeriDuplikat(
                naziv,
                studijskiProgramId,
                id
        );

        StudijskiProgram studijskiProgram
                = findStudijskiProgramById(
                        studijskiProgramId
                );

        modulMapper.updateEntity(
                modul,
                request
        );

        modul.setStudijskiProgram(
                studijskiProgram
        );

        Modul izmijenjeniModul
                = modulRepository.save(modul);

        return modulMapper.toDto(
                izmijenjeniModul
        );
    }

    @Override
    public void delete(Long id) {

        Modul modul = findModulById(id);

        modulRepository.delete(modul);
    }

    @Override
    @Transactional(readOnly = true)
    public EspbPregledDto getEspbPregled(
            Long modulId) {

        Modul modul = findModulById(modulId);

        /*
         * Obavezni predmeti konkretnog modula.
         */
        List<ModulskiPredmet> obavezniPredmeti
                = modulskiPredmetRepository
                        .findByModul_IdAndObavezanTrue(
                                modulId
                        );

        /*
         * Izborne pozicije konkretnog modula.
         */
        List<IzbornaPozicija> izbornePozicije
                = izbornaPozicijaRepository
                        .findByModul_Id(
                                modulId
                        );

        /*
         * Zajedničke izborne pozicije cijelog
         * studijskog programa.
         */
        List<IzbornaPozicija> zajednickeIzbornePozicije
                = izbornaPozicijaRepository
                        .findByStudijskiProgram_Id(
                                modul.getStudijskiProgram().getId()
                        );

        /*
         * Zajednički obavezni predmeti
         * studijskog programa.
         */
        List<ZajednickiPredmet> zajednickiPredmeti
                = zajednickiPredmetRepository
                        .findByStudijskiProgram_Id(
                                modul.getStudijskiProgram().getId()
                        );

        List<EspbPoGodiniDto> espbPoGodinama
                = new ArrayList<>();

        int ukupnoIzracunatiEspb = 0;

        int trajanjeGodina
                = modul.getStudijskiProgram()
                        .getTrajanjeGodina();

        for (int godina = 1;
                godina <= trajanjeGodina;
                godina++) {

            int trenutnaGodina = godina;

            /*
             * Obavezni ESPB konkretnog modula.
             */
            int obavezniEspb = obavezniPredmeti
                    .stream()
                    .filter(modulskiPredmet
                            -> modulskiPredmet
                            .getGodinaStudija()
                            .equals(trenutnaGodina)
                    )
                    .mapToInt(modulskiPredmet
                            -> modulskiPredmet
                            .getPredmet()
                            .getEspb()
                    )
                    .sum();

            /*
             * Zajednički obavezni ESPB programa.
             */
            int zajednickiEspb = zajednickiPredmeti
                    .stream()
                    .filter(zajednickiPredmet
                            -> zajednickiPredmet
                            .getGodinaStudija()
                            .equals(trenutnaGodina)
                    )
                    .mapToInt(zajednickiPredmet
                            -> zajednickiPredmet
                            .getPredmet()
                            .getEspb()
                    )
                    .sum();

            /*
             * Izborni ESPB konkretnog modula.
             */
            int izborniEspb = 0;

            for (IzbornaPozicija pozicija
                    : izbornePozicije) {

                int godinaPozicije
                        = (pozicija.getSemestar() + 1) / 2;

                if (godinaPozicije != trenutnaGodina) {
                    continue;
                }

                List<IzbornaStavka> stavke
                        = izbornaStavkaRepository
                                .findByIzbornaPozicija_Id(
                                        pozicija.getId()
                                );

                if (stavke.isEmpty()) {
                    continue;
                }

                Integer espbJednogPredmeta
                        = stavke.get(0)
                                .getPredmet()
                                .getEspb();

                izborniEspb
                        += pozicija.getBrojKojiSeBira()
                        * espbJednogPredmeta;
            }

            /*
             * Zajedničke izborne pozicije
             * studijskog programa.
             */
            for (IzbornaPozicija pozicija
                    : zajednickeIzbornePozicije) {

                int godinaPozicije
                        = (pozicija.getSemestar() + 1) / 2;

                if (godinaPozicije != trenutnaGodina) {
                    continue;
                }

                List<IzbornaStavka> stavke
                        = izbornaStavkaRepository
                                .findByIzbornaPozicija_Id(
                                        pozicija.getId()
                                );

                if (stavke.isEmpty()) {
                    continue;
                }

                Integer espbJednogPredmeta
                        = stavke.get(0)
                                .getPredmet()
                                .getEspb();

                izborniEspb
                        += pozicija.getBrojKojiSeBira()
                        * espbJednogPredmeta;
            }

            /*
             * Ukupno za godinu:
             *
             * zajednički obavezni
             * + modulski obavezni
             * + svi izborni.
             */
            int ukupnoEspb
                    = zajednickiEspb
                    + obavezniEspb
                    + izborniEspb;

            ukupnoIzracunatiEspb
                    += ukupnoEspb;

            /*
             * Na frontendu pod "Obavezni" prikazujemo
             * zajedničke obavezne + obavezne modula.
             */
            int prikazObavezniEspb
                    = zajednickiEspb
                    + obavezniEspb;

            EspbPoGodiniDto pregledGodine
                    = new EspbPoGodiniDto(
                            godina,
                            zajednickiEspb,
                            prikazObavezniEspb,
                            izborniEspb,
                            ukupnoEspb
                    );

            espbPoGodinama.add(
                    pregledGodine
            );
        }

        Integer deklarisaniUkupnoEspb
                = modul.getStudijskiProgram()
                        .getUkupnoEspb();

        EspbPregledDto pregled
                = new EspbPregledDto();

        pregled.setStudijskiProgramId(
                modul.getStudijskiProgram().getId()
        );

        pregled.setStudijskiProgramNaziv(
                modul.getStudijskiProgram().getNaziv()
        );

        pregled.setModulId(
                modul.getId()
        );

        pregled.setModulNaziv(
                modul.getNaziv()
        );

        pregled.setDeklarisaniUkupnoEspb(
                deklarisaniUkupnoEspb
        );

        pregled.setIzracunatiUkupnoEspb(
                ukupnoIzracunatiEspb
        );

        pregled.setIspravanUkupanBrojEspb(
                deklarisaniUkupnoEspb.equals(
                        ukupnoIzracunatiEspb
                )
        );

        pregled.setEspbPoGodinama(
                espbPoGodinama
        );

        return pregled;
    }

    private void provjeriDuplikat(
            String naziv,
            Long studijskiProgramId,
            Long trenutniId) {

        boolean postoji;

        if (trenutniId == null) {

            postoji = modulRepository
                    .existsByNazivAndStudijskiProgramId(
                            naziv,
                            studijskiProgramId
                    );

        } else {

            postoji = modulRepository
                    .existsByNazivAndStudijskiProgramIdAndIdNot(
                            naziv,
                            studijskiProgramId,
                            trenutniId
                    );
        }

        if (postoji) {

            throw new BusinessException(
                    "Modul sa nazivom '"
                    + naziv
                    + "' već postoji na izabranom "
                    + "studijskom programu."
            );
        }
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

    private StudijskiProgram
            findStudijskiProgramById(Long id) {

        return studijskiProgramRepository
                .findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Studijski program nije pronađen. ID: "
                        + id
                )
                );
    }
}
