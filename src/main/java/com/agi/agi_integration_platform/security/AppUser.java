package com.agi.agi_integration_platform.security;

import com.agi.agi_integration_platform.entities.Cotisation;
import com.agi.agi_integration_platform.entities.ProjectIG;
import jakarta.persistence.*;
import lombok.Data;

import java.util.*;

@Entity
@Data
@Table(name = "users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private boolean enabled = true;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String nationalite;
    private String statutResidence;
    private String niveauEtude;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    // Liste des projets créés par l'utilisateur
    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectIG> projetsCrees = new ArrayList<>();

    // Liste des projets où il est conseiller
    @OneToMany(mappedBy = "conseiller", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectIG> projetsConseilles = new ArrayList<>();

    // Liste des projets où il est bénéficiaire
    @OneToMany(mappedBy = "beneficiaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectIG> projetsBeneficiaire = new ArrayList<>();

    // Cotisations de l'utilisateur
    @OneToMany(mappedBy = "appUser", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cotisation> cotisations = new ArrayList<>();
}
