package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.Modul;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModulRepository extends JpaRepository<Modul, Long> {

    boolean existsByNazivAndStudijskiProgramId(
            String naziv,
            Long studijskiProgramId
    );

    boolean existsByNazivAndStudijskiProgramIdAndIdNot(
            String naziv,
            Long studijskiProgramId,
            Long id
    );

    List<Modul> findByStudijskiProgram_Id(
            Long studijskiProgramId
    );
}
