package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.ZajednickiPredmet;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ZajednickiPredmetRepository
        extends JpaRepository<ZajednickiPredmet, Long> {

    boolean existsByStudijskiProgram_IdAndPredmet_Id(
            Long studijskiProgramId,
            Long predmetId
    );

    boolean existsByStudijskiProgram_IdAndPredmet_IdAndIdNot(
            Long studijskiProgramId,
            Long predmetId,
            Long id
    );

    List<ZajednickiPredmet> findByStudijskiProgram_Id(
            Long studijskiProgramId
    );
}
