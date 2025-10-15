package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.ServiceConsulaire;
import com.agi.agi_integration_platform.service.ServiceConsulaireService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ServiceConsulaireServiceImpl implements ServiceConsulaireService {
    @Override
    public ServiceConsulaire enregistrer(ServiceConsulaire serviceConsulaire) {
        return null;
    }

    @Override
    public Optional<ServiceConsulaire> trouverParId(Long id) {
        return Optional.empty();
    }

    @Override
    public List<ServiceConsulaire> listerTous() {
        return List.of();
    }

    @Override
    public void supprimer(Long id) {

    }
}
