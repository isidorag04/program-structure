package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.Predmet;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PredmetRepository extends JpaRepository<Predmet, Long> {

    boolean existsBySifra(String sifra);

    boolean existsBySifraAndIdNot(String sifra, Long id);

    List<Predmet> findByNazivContainingIgnoreCaseOrSifraContainingIgnoreCase(
            String naziv,
            String sifra
    );
}
