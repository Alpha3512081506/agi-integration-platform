package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.Evenement;
import com.agi.agi_integration_platform.service.EvenementService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class EvenementServiceimpl implements EvenementService {
    @Override
    public Evenement enregistrer(Evenement evenement) {
        return null;
    }

    @Override
    public Optional<Evenement> trouverParId(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Evenement> listerTous() {
        return List.of();
    }

    @Override
    public void supprimer(Long id) {

    }
}
