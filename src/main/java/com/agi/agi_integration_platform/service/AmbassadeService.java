package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.entities.Ambassade;

import java.util.List;
import java.util.Optional;

public interface AmbassadeService {
    Ambassade enregistrer(Ambassade ambassade);
    Optional<Ambassade> trouverParId(Long id);
    List<Ambassade> listerTous();
    void supprimer(Long id);
}
