package com.agi.agi_integration_platform.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Galerie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    @Column(length = 2000)
    private String description;

    @OneToMany(mappedBy = "galerie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Image> images;
}
