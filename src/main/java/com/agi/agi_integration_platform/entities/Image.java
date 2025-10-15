package com.agi.agi_integration_platform.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String url;
    private String alt;

    @ManyToOne
    @JoinColumn(name = "galerie_id")
    private Galerie galerie;
}
