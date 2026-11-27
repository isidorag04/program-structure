/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.security;

import com.fon.strukturastudijskihprograma.model.Administrator;
import com.fon.strukturastudijskihprograma.repository.AdministratorRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final AdministratorRepository administratorRepository;

    public CustomUserDetailsService(
            AdministratorRepository administratorRepository) {

        this.administratorRepository
                = administratorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(
            String username)
            throws UsernameNotFoundException {

        Administrator administrator
                = administratorRepository
                        .findByUsername(username)
                        .orElseThrow(()
                                -> new UsernameNotFoundException(
                                "Administrator sa korisničkim imenom '"
                                + username
                                + "' nije pronađen."
                        )
                        );

        return User.builder()
                .username(administrator.getUsername())
                .password(administrator.getPassword())
                .authorities("ADMIN")
                .build();
    }
}
