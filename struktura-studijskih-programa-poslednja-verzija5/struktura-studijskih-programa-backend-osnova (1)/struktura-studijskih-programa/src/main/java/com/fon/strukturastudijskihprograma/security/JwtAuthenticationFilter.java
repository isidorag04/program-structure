/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final CustomUserDetailsService customUserDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            CustomUserDetailsService customUserDetailsService) {

        this.jwtService = jwtService;
        this.customUserDetailsService
                = customUserDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorizationHeader
                = request.getHeader("Authorization");

        /*
         * Ako nema Authorization headera ili ne počinje
         * riječju Bearer, nastavljamo bez autentifikacije.
         */
        if (authorizationHeader == null
                || !authorizationHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }

        /*
         * Uklanjamo "Bearer " i ostaje samo JWT token.
         */
        String token
                = authorizationHeader.substring(7);

        String username;

        try {
            username = jwtService.extractUsername(token);
        } catch (Exception ex) {

            /*
             * Token je neispravan, istekao ili ima
             * pogrešan potpis.
             */
            filterChain.doFilter(request, response);
            return;
        }

        /*
         * Provjeravamo da korisnik već nije autentifikovan
         * u trenutnom zahtjevu.
         */
        if (username != null
                && SecurityContextHolder
                        .getContext()
                        .getAuthentication() == null) {

            UserDetails userDetails
                    = customUserDetailsService
                            .loadUserByUsername(username);

            if (jwtService.isTokenValid(
                    token,
                    userDetails.getUsername())) {

                UsernamePasswordAuthenticationToken authentication
                        = UsernamePasswordAuthenticationToken
                                .authenticated(
                                        userDetails,
                                        null,
                                        userDetails
                                                .getAuthorities()
                                );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);
            }
        }

        filterChain.doFilter(request, response);
    }
}
