package com.agi.agi_integration_platform.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Ambassade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String address;
    private String telephone;
    private String email;
    private String siteWeb;
    private String heuresOuverture;

    @Column(length = 2000)
    private String description;

    // Getters & Setters
}

