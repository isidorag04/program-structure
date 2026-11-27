package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.IzbornaPozicija;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IzbornaPozicijaRepository
        extends JpaRepository<IzbornaPozicija, Long> {

    boolean existsByNazivIgnoreCaseAndSemestarAndModul_Id(
            String naziv,
            Integer semestar,
            Long modulId
    );

    boolean existsByNazivIgnoreCaseAndSemestarAndModul_IdAndIdNot(
            String naziv,
            Integer semestar,
            Long modulId,
            Long id
    );

    List<IzbornaPozicija> findByModul_Id(
            Long modulId
    );

    List<IzbornaPozicija> findByStudijskiProgram_Id(
            Long studijskiProgramId
    );
}
