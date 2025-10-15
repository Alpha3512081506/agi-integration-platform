package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.entities.Cotisation;

import java.util.List;
import java.util.Optional;

public interface CotisationServicell {
    Cotisation enregistrer(Cotisation cotisation);

   //List<Cotisation> listerParMembre(Long membreId);

    Optional<Cotisation> trouverParId(Long id);

    List<Cotisation> listerTous();

    void supprimer(Long id);
}
