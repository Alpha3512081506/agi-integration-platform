package com.agi.agi_integration_platform.entities;

/**
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Entity

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Membre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String motDePasse;
    private String nationalite;
    private String statutResidence;
    private String niveauEtude;

    @OneToMany(mappedBy = "membre")
    private List<ProjectIG> projets;

    @OneToMany(mappedBy = "membre")
    private List<Cotisation> cotisations;

    // Getters & Setters
}

 **/