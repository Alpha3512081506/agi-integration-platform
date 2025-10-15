package com.agi.agi_integration_platform.entities;

import com.agi.agi_integration_platform.security.AppUser;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ProjectIG {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private String typeProjet; // "formation", "regroupement", etc.
    private String statut;     // "en cours", "accompli", etc.

    private String niveauEtudes;
    private String objectifs;
    private String besoinsIdentifies;

    private LocalDate dateCreation;
    private LocalDate dateDebut;
    private LocalDate dateFinPrevue;

    @ManyToOne
    @JoinColumn(name = "created_by_id")
    private AppUser createdBy;

    @ManyToOne
    @JoinColumn(name = "conseiller_id")
    private AppUser conseiller;

    @ManyToOne
    @JoinColumn(name = "beneficiaire_id")
    private AppUser beneficiaire;
}
