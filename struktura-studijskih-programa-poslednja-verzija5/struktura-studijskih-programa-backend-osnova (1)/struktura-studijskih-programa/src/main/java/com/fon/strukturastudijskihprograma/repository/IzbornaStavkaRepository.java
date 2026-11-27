package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.IzbornaStavka;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IzbornaStavkaRepository
        extends JpaRepository<IzbornaStavka, Long> {

    boolean existsByIzbornaPozicija_IdAndPredmet_Id(
            Long izbornaPozicijaId,
            Long predmetId
    );

    boolean existsByIzbornaPozicija_IdAndPredmet_IdAndIdNot(
            Long izbornaPozicijaId,
            Long predmetId,
            Long id
    );

    boolean existsByIzbornaPozicija_IdAndRedniBroj(
            Long izbornaPozicijaId,
            Integer redniBroj
    );

    boolean existsByIzbornaPozicija_IdAndRedniBrojAndIdNot(
            Long izbornaPozicijaId,
            Integer redniBroj,
            Long id
    );

    List<IzbornaStavka> findByIzbornaPozicija_Id(
            Long izbornaPozicijaId
    );
}
