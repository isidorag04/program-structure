package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.StudijskiProgram;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudijskiProgramRepository
        extends JpaRepository<StudijskiProgram, Long> {

    boolean existsByNazivIgnoreCase(String naziv);

    boolean existsByNazivIgnoreCaseAndIdNot(
            String naziv,
            Long id
    );

    List<StudijskiProgram> findByNazivContainingIgnoreCase(
            String naziv
    );
}
