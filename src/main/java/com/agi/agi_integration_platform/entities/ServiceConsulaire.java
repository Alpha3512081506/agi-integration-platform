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
public class ServiceConsulaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomService;

    @Column(length = 5000)
    private String description;

    private String documentsRequis;
    private String contactEmail;
    private String contactTelephone;

    // Getters & Setters
}
