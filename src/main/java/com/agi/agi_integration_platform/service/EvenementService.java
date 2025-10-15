package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.entities.Evenement;

import java.util.List;
import java.util.Optional;

public interface EvenementService {
    Evenement enregistrer(Evenement evenement);
    Optional<Evenement> trouverParId(Long id);
    List<Evenement> listerTous();
    void supprimer(Long id);
}
