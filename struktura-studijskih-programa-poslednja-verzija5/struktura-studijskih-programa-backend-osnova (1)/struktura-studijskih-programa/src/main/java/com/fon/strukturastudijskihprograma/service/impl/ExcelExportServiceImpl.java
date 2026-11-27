package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.EspbPoGodiniDto;
import com.fon.strukturastudijskihprograma.dto.EspbPregledDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaPozicijaDto;
import com.fon.strukturastudijskihprograma.dto.IzbornaStavkaDto;
import com.fon.strukturastudijskihprograma.dto.ModulDto;
import com.fon.strukturastudijskihprograma.dto.ModulskiPredmetDto;
import com.fon.strukturastudijskihprograma.dto.PredmetDto;
import com.fon.strukturastudijskihprograma.dto.StudijskiProgramDto;
import com.fon.strukturastudijskihprograma.service.ExcelExportService;
import com.fon.strukturastudijskihprograma.service.IzbornaPozicijaService;
import com.fon.strukturastudijskihprograma.service.IzbornaStavkaService;
import com.fon.strukturastudijskihprograma.service.ModulService;
import com.fon.strukturastudijskihprograma.service.ModulskiPredmetService;
import com.fon.strukturastudijskihprograma.service.PredmetService;
import com.fon.strukturastudijskihprograma.service.StudijskiProgramService;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.stereotype.Service;

@Service
public class ExcelExportServiceImpl
        implements ExcelExportService {

    private final StudijskiProgramService studijskiProgramService;
    private final ModulService modulService;
    private final PredmetService predmetService;
    private final ModulskiPredmetService modulskiPredmetService;
    private final IzbornaPozicijaService izbornaPozicijaService;
    private final IzbornaStavkaService izbornaStavkaService;

    public ExcelExportServiceImpl(
            StudijskiProgramService studijskiProgramService,
            ModulService modulService,
            PredmetService predmetService,
            ModulskiPredmetService modulskiPredmetService,
            IzbornaPozicijaService izbornaPozicijaService,
            IzbornaStavkaService izbornaStavkaService) {

        this.studijskiProgramService = studijskiProgramService;
        this.modulService = modulService;
        this.predmetService = predmetService;
        this.modulskiPredmetService = modulskiPredmetService;
        this.izbornaPozicijaService = izbornaPozicijaService;
        this.izbornaStavkaService = izbornaStavkaService;
    }

    @Override
    public byte[] exportStudijskiProgram(
            Long studijskiProgramId) {

        StudijskiProgramDto program
                = studijskiProgramService.findById(
                        studijskiProgramId
                );

        List<ModulDto> moduli
                = modulService.findByStudijskiProgramId(
                        studijskiProgramId
                );

        List<PredmetDto> sviPredmeti
                = predmetService.findAll();

        List<ModulskiPredmetDto> sviModulskiPredmeti
                = modulskiPredmetService.findAll();

        try (
                Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream output
                = new ByteArrayOutputStream()) {

            CellStyle headerStyle
                    = kreirajHeaderStyle(workbook);

            kreirajProgramSheet(
                    workbook,
                    program,
                    headerStyle
            );

            kreirajModuleSheet(
                    workbook,
                    moduli,
                    headerStyle
            );

            kreirajPredmeteSheet(
                    workbook,
                    moduli,
                    sviModulskiPredmeti,
                    sviPredmeti,
                    headerStyle
            );

            kreirajIzbornePozicijeSheet(
                    workbook,
                    moduli,
                    headerStyle
            );

            kreirajEspbSheet(
                    workbook,
                    moduli,
                    headerStyle
            );

            workbook.write(output);

            return output.toByteArray();

        } catch (IOException exception) {
            throw new RuntimeException(
                    "Greška pri kreiranju Excel fajla.",
                    exception
            );
        }
    }

    private CellStyle kreirajHeaderStyle(
            Workbook workbook) {

        CellStyle style
                = workbook.createCellStyle();

        Font font
                = workbook.createFont();

        font.setBold(true);

        style.setFont(font);

        return style;
    }

    private void kreirajProgramSheet(
            Workbook workbook,
            StudijskiProgramDto program,
            CellStyle headerStyle) {

        Sheet sheet
                = workbook.createSheet(
                        "Studijski program"
                );

        Row header = sheet.createRow(0);

        String[] kolone = {
            "Naziv",
            "Stepen studija",
            "Trajanje",
            "Ukupno ESPB"
        };

        kreirajHeader(
                header,
                kolone,
                headerStyle
        );

        Row row = sheet.createRow(1);

        row.createCell(0)
                .setCellValue(program.getNaziv());

        row.createCell(1)
                .setCellValue(
                        program.getStepenStudija().toString()
                );

        row.createCell(2)
                .setCellValue(
                        program.getTrajanjeGodina()
                );

        row.createCell(3)
                .setCellValue(
                        program.getUkupnoEspb()
                );

        autoSize(sheet, kolone.length);
    }

    private void kreirajModuleSheet(
            Workbook workbook,
            List<ModulDto> moduli,
            CellStyle headerStyle) {

        Sheet sheet
                = workbook.createSheet("Moduli");

        Row header
                = sheet.createRow(0);

        String[] kolone = {
            "ID",
            "Naziv modula"
        };

        kreirajHeader(
                header,
                kolone,
                headerStyle
        );

        int red = 1;

        for (ModulDto modul : moduli) {

            Row row
                    = sheet.createRow(red++);

            row.createCell(0)
                    .setCellValue(
                            modul.getId()
                    );

            row.createCell(1)
                    .setCellValue(
                            modul.getNaziv()
                    );
        }

        autoSize(sheet, kolone.length);
    }

    private void kreirajPredmeteSheet(
            Workbook workbook,
            List<ModulDto> moduli,
            List<ModulskiPredmetDto> modulskiPredmeti,
            List<PredmetDto> sviPredmeti,
            CellStyle headerStyle) {

        Sheet sheet
                = workbook.createSheet("Predmeti");

        Row header
                = sheet.createRow(0);

        String[] kolone = {
            "Modul",
            "Godina",
            "Semestar",
            "Šifra",
            "Predmet",
            "ESPB",
            "Status"
        };

        kreirajHeader(
                header,
                kolone,
                headerStyle
        );

        int red = 1;

        for (ModulDto modul : moduli) {

            List<ModulskiPredmetDto> predmetiModula
                    = modulskiPredmeti.stream()
                            .filter(mp
                                    -> mp.getModulId()
                                    .equals(
                                            modul.getId()
                                    )
                            )
                            .toList();

            for (ModulskiPredmetDto mp
                    : predmetiModula) {

                PredmetDto predmet
                        = sviPredmeti.stream()
                                .filter(p
                                        -> p.getId()
                                        .equals(
                                                mp.getPredmetId()
                                        )
                                )
                                .findFirst()
                                .orElse(null);

                if (predmet == null) {
                    continue;
                }

                Row row
                        = sheet.createRow(red++);

                row.createCell(0)
                        .setCellValue(
                                modul.getNaziv()
                        );

                row.createCell(1)
                        .setCellValue(
                                mp.getGodinaStudija()
                        );

                row.createCell(2)
                        .setCellValue(
                                mp.getSemestar()
                        );

                row.createCell(3)
                        .setCellValue(
                                predmet.getSifra()
                        );

                row.createCell(4)
                        .setCellValue(
                                predmet.getNaziv()
                        );

                row.createCell(5)
                        .setCellValue(
                                predmet.getEspb()
                        );

                row.createCell(6)
                        .setCellValue(
                                Boolean.TRUE.equals(
                                        mp.getObavezan()
                                )
                                ? "Obavezan"
                                : "Izborni"
                        );
            }
        }

        autoSize(sheet, kolone.length);
    }

    private void kreirajIzbornePozicijeSheet(
            Workbook workbook,
            List<ModulDto> moduli,
            CellStyle headerStyle) {

        Sheet sheet
                = workbook.createSheet(
                        "Izborne pozicije"
                );

        Row header
                = sheet.createRow(0);

        String[] kolone = {
            "Modul",
            "Izborna pozicija",
            "Semestar",
            "Bira se",
            "Redni broj",
            "Predmet",
            "Šifra predmeta"
        };

        kreirajHeader(
                header,
                kolone,
                headerStyle
        );

        int red = 1;

        for (ModulDto modul : moduli) {

            List<IzbornaPozicijaDto> pozicije
                    = izbornaPozicijaService
                            .findByModulId(
                                    modul.getId()
                            );

            for (IzbornaPozicijaDto pozicija
                    : pozicije) {

                List<IzbornaStavkaDto> stavke
                        = izbornaStavkaService
                                .findByIzbornaPozicijaId(
                                        pozicija.getId()
                                );

                if (stavke.isEmpty()) {

                    Row row
                            = sheet.createRow(red++);

                    row.createCell(0)
                            .setCellValue(
                                    modul.getNaziv()
                            );

                    row.createCell(1)
                            .setCellValue(
                                    pozicija.getNaziv()
                            );

                    row.createCell(2)
                            .setCellValue(
                                    pozicija.getSemestar()
                            );

                    row.createCell(3)
                            .setCellValue(
                                    pozicija.getBrojKojiSeBira()
                            );

                    continue;
                }

                for (IzbornaStavkaDto stavka
                        : stavke) {

                    Row row
                            = sheet.createRow(red++);

                    row.createCell(0)
                            .setCellValue(
                                    modul.getNaziv()
                            );

                    row.createCell(1)
                            .setCellValue(
                                    pozicija.getNaziv()
                            );

                    row.createCell(2)
                            .setCellValue(
                                    pozicija.getSemestar()
                            );

                    row.createCell(3)
                            .setCellValue(
                                    pozicija.getBrojKojiSeBira()
                            );

                    row.createCell(4)
                            .setCellValue(
                                    stavka.getRedniBroj()
                            );

                    row.createCell(5)
                            .setCellValue(
                                    stavka.getPredmetNaziv()
                            );

                    row.createCell(6)
                            .setCellValue(
                                    stavka.getPredmetSifra()
                            );
                }
            }
        }

        autoSize(sheet, kolone.length);
    }

    private void kreirajEspbSheet(
            Workbook workbook,
            List<ModulDto> moduli,
            CellStyle headerStyle) {

        Sheet sheet
                = workbook.createSheet(
                        "ESPB pregled"
                );

        Row header
                = sheet.createRow(0);

        String[] kolone = {
            "Modul",
            "Godina",
            "Obavezni ESPB",
            "Izborni ESPB",
            "Ukupno ESPB",
            "Deklarisano",
            "Izračunato",
            "Status"
        };

        kreirajHeader(
                header,
                kolone,
                headerStyle
        );

        int red = 1;

        for (ModulDto modul : moduli) {

            EspbPregledDto pregled
                    = modulService.getEspbPregled(
                            modul.getId()
                    );

            for (EspbPoGodiniDto godina
                    : pregled.getEspbPoGodinama()) {

                Row row
                        = sheet.createRow(red++);

                row.createCell(0)
                        .setCellValue(
                                modul.getNaziv()
                        );

                row.createCell(1)
                        .setCellValue(
                                godina.getGodinaStudija()
                        );

                row.createCell(2)
                        .setCellValue(
                                godina.getObavezniEspb()
                        );

                row.createCell(3)
                        .setCellValue(
                                godina.getIzborniEspb()
                        );

                row.createCell(4)
                        .setCellValue(
                                godina.getUkupnoEspb()
                        );

                row.createCell(5)
                        .setCellValue(
                                pregled.getDeklarisaniUkupnoEspb()
                        );

                row.createCell(6)
                        .setCellValue(
                                pregled.getIzracunatiUkupnoEspb()
                        );

                row.createCell(7)
                        .setCellValue(
                                Boolean.TRUE.equals(
                                        pregled.getIspravanUkupanBrojEspb()
                                )
                                ? "ISPRAVNO"
                                : "NIJE ISPRAVNO"
                        );
            }
        }

        autoSize(sheet, kolone.length);
    }

    private void kreirajHeader(
            Row row,
            String[] nazivi,
            CellStyle style) {

        for (int i = 0;
                i < nazivi.length;
                i++) {

            Cell cell
                    = row.createCell(i);

            cell.setCellValue(
                    nazivi[i]
            );

            cell.setCellStyle(style);
        }
    }

    private void autoSize(
            Sheet sheet,
            int brojKolona) {

        for (int i = 0;
                i < brojKolona;
                i++) {

            sheet.autoSizeColumn(i);
        }
    }
}
