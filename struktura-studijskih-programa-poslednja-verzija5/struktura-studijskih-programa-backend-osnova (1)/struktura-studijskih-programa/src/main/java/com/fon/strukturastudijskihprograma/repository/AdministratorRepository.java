package com.fon.strukturastudijskihprograma.repository;

import com.fon.strukturastudijskihprograma.model.Administrator;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministratorRepository
        extends JpaRepository<Administrator, Long> {

    Optional<Administrator> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByUsernameAndIdNot(String username, Long id);
}
