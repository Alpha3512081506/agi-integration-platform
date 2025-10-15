package com.agi.agi_integration_platform.entities;

import com.agi.agi_integration_platform.security.AppUser;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String niveauEtudes;
    private String statut;
    private String metier;
    private String bio;

    @OneToOne
    private AppUser user;
}
