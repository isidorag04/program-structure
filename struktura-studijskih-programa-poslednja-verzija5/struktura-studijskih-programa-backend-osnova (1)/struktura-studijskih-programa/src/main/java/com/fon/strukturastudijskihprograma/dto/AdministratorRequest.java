/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.fon.strukturastudijskihprograma.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AdministratorRequest {

    @NotBlank(message = "Korisničko ime je obavezno.")
    @Size(
            min = 4,
            max = 30,
            message = "Korisničko ime mora imati između 4 i 30 karaktera."
    )
    private String username;

    @NotBlank(message = "Lozinka je obavezna.")
    @Size(
            min = 6,
            max = 100,
            message = "Lozinka mora imati između 6 i 100 karaktera."
    )
    private String password;

    @NotBlank(message = "Ime je obavezno.")
    @Size(
            max = 50,
            message = "Ime može imati najviše 50 karaktera."
    )
    private String ime;

    @NotBlank(message = "Prezime je obavezno.")
    @Size(
            max = 50,
            message = "Prezime može imati najviše 50 karaktera."
    )
    private String prezime;

    @NotNull(message = "Studijski program je obavezan.")
    private Long studijskiProgramId;

    public AdministratorRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public Long getStudijskiProgramId() {
        return studijskiProgramId;
    }

    public void setStudijskiProgramId(Long studijskiProgramId) {
        this.studijskiProgramId = studijskiProgramId;
    }
}
