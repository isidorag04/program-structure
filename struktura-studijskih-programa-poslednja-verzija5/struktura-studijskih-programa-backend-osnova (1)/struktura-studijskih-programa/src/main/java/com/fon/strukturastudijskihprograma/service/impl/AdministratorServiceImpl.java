package com.fon.strukturastudijskihprograma.service.impl;

import com.fon.strukturastudijskihprograma.dto.AdministratorDto;
import com.fon.strukturastudijskihprograma.dto.AdministratorRequest;
import com.fon.strukturastudijskihprograma.exception.BusinessException;
import com.fon.strukturastudijskihprograma.mapper.AdministratorMapper;
import com.fon.strukturastudijskihprograma.model.Administrator;
import com.fon.strukturastudijskihprograma.model.StudijskiProgram;
import com.fon.strukturastudijskihprograma.repository.AdministratorRepository;
import com.fon.strukturastudijskihprograma.repository.StudijskiProgramRepository;
import com.fon.strukturastudijskihprograma.exception.ResourceNotFoundException;
import com.fon.strukturastudijskihprograma.service.AdministratorService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.fon.strukturastudijskihprograma.dto.LoginRequest;
import com.fon.strukturastudijskihprograma.dto.LoginResponse;
import com.fon.strukturastudijskihprograma.security.JwtService;

@Service
@Transactional
public class AdministratorServiceImpl implements AdministratorService {

    private final AdministratorRepository administratorRepository;
    private final StudijskiProgramRepository studijskiProgramRepository;
    private final AdministratorMapper administratorMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AdministratorServiceImpl(
            AdministratorRepository administratorRepository,
            PasswordEncoder passwordEncoder,
            StudijskiProgramRepository studijskiProgramRepository, 
            AdministratorMapper administratorMapper, 
            JwtService jwtService) {

        this.administratorRepository = administratorRepository;
        this.passwordEncoder = passwordEncoder;
        this.studijskiProgramRepository = studijskiProgramRepository;
        this.administratorMapper = administratorMapper;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdministratorDto> findAll() {

        return administratorRepository.findAll()
                .stream()
                .map(administratorMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AdministratorDto findById(Long id) {

        Administrator administrator = findAdministratorById(id);

        return administratorMapper.toDto(administrator);
    }

    @Override
    public AdministratorDto create(AdministratorRequest request) {

        if (administratorRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException(
                    "Administrator sa korisničkim imenom '"
                    + request.getUsername()
                    + "' već postoji."
            );
        }

        Administrator administrator = new Administrator();

        administratorMapper.updateEntity(
                administrator,
                request
        );

        administrator.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        StudijskiProgram studijskiProgram
                = findStudijskiProgramById(
                        request.getStudijskiProgramId()
                );

        administrator.setStudijskiProgram(studijskiProgram);

        Administrator sacuvaniAdministrator
                = administratorRepository.save(administrator);

        return administratorMapper.toDto(sacuvaniAdministrator);
    }

    @Override
    public AdministratorDto update(
            Long id,
            AdministratorRequest request) {

        Administrator administrator
                = findAdministratorById(id);

        if (administratorRepository.existsByUsernameAndIdNot(
                request.getUsername(),
                id)) {

            throw new BusinessException(
                    "Administrator sa korisničkim imenom '"
                    + request.getUsername()
                    + "' već postoji."
            );
        }

        administratorMapper.updateEntity(
                administrator,
                request
        );

        administrator.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        StudijskiProgram studijskiProgram
                = findStudijskiProgramById(
                        request.getStudijskiProgramId()
                );

        administrator.setStudijskiProgram(studijskiProgram);

        Administrator izmijenjeniAdministrator
                = administratorRepository.save(administrator);

        return administratorMapper.toDto(
                izmijenjeniAdministrator
        );
    }

    @Override
    public void delete(Long id) {

        Administrator administrator
                = findAdministratorById(id);

        administratorRepository.delete(administrator);
    }

    private Administrator findAdministratorById(Long id) {

        return administratorRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Administrator nije pronađen. ID: " + id
                )
                );
    }

    private StudijskiProgram findStudijskiProgramById(Long id) {

        return studijskiProgramRepository.findById(id)
                .orElseThrow(()
                        -> new ResourceNotFoundException(
                        "Studijski program nije pronađen. ID: " + id
                )
                );
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {

        Administrator administrator
                = administratorRepository
                        .findByUsername(request.getUsername())
                        .orElseThrow(()
                                -> new BusinessException(
                                "Pogrešno korisničko ime ili lozinka."
                        )
                        );

        boolean ispravnaLozinka = passwordEncoder.matches(
                request.getPassword(),
                administrator.getPassword()
        );

        if (!ispravnaLozinka) {
            throw new BusinessException(
                    "Pogrešno korisničko ime ili lozinka."
            );
        }

        LoginResponse response = new LoginResponse();

        String token = jwtService.generateToken(
                administrator.getUsername()
        );

        response.setToken(token);

        response.setId(administrator.getId());
        response.setUsername(administrator.getUsername());
        response.setIme(administrator.getIme());
        response.setPrezime(administrator.getPrezime());

        if (administrator.getStudijskiProgram() != null) {
            response.setStudijskiProgramId(
                    administrator.getStudijskiProgram().getId()
            );

            response.setStudijskiProgramNaziv(
                    administrator.getStudijskiProgram().getNaziv()
            );
        }

        return response;
    }
}
