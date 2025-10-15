/**
package com.agi.agi_integration_platform.service;


import com.agi.agi_integration_platform.entities.Membre;

import java.util.List;
import java.util.Optional;

public interface MembreService {
    Membre enregistrer(Membre membre);
    Optional<Membre> trouverParId(Long id);
    Optional<Membre> trouverParEmail(String email);
    List<Membre> listerTous();
    void supprimer(Long id);
}
**/