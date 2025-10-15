package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.entities.ServiceConsulaire;

import java.util.List;
import java.util.Optional;

public interface ServiceConsulaireService {
    ServiceConsulaire enregistrer(ServiceConsulaire serviceConsulaire);
    Optional<ServiceConsulaire> trouverParId(Long id);
    List<ServiceConsulaire> listerTous();
    void supprimer(Long id);
}
