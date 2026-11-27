package com.fon.strukturastudijskihprograma.config;

import com.fon.strukturastudijskihprograma.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter) {

        this.jwtAuthenticationFilter
                = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(session
                        -> session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS
                )
                )
                .authorizeHttpRequests(auth -> auth
                /*
                         * Login mora biti dostupan bez tokena.
                 */
                .requestMatchers(
                        "/api/administratori/login"
                )
                .permitAll()
                /*
                         * Svi GET zahtjevi mogu bez prijave.
                 */
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/**"
                )
                .permitAll()
                /*
                         * Sve ostale API operacije
                         * zahtijevaju prijavljenog korisnika.
                 */
                .requestMatchers("/api/**")
                .authenticated()
                .anyRequest()
                .permitAll()
                )
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
