package com.arabsoft.formation.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class AssujettiDTO {
    private String nom;
    private String prenom;
    private String cin;
    private LocalDate dateNaissance;
    private String lieuNaissance;
    private LocalDate delivrance;
    private String lieuDelivrance;
    private String adresse;
    private String email;
    private String telephone;
}