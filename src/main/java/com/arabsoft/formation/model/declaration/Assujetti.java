package com.arabsoft.formation.model.declaration;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

import com.arabsoft.formation.model.framework.ObjetPersistant;
@Data
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Assujetti extends ObjetPersistant {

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