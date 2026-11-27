package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.ModulskiPredmet;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModulskiPredmetRepository
        extends JpaRepository<ModulskiPredmet, Long> {

    List<ModulskiPredmet> findByModul_IdAndObavezanTrue(
            Long modulId
    );

    List<ModulskiPredmet> findByModul_Id(
            Long modulId
    );

    boolean existsByModul_IdAndPredmet_Id(
            Long modulId,
            Long predmetId
    );

    boolean existsByModul_IdAndPredmet_IdAndIdNot(
            Long modulId,
            Long predmetId,
            Long id
    );

    boolean existsByModul_IdAndPredmet_IdAndObavezanFalseAndSemestar(
            Long modulId,
            Long predmetId,
            Integer semestar
    );
}
