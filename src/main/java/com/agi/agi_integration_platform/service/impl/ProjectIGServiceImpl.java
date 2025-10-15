package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.ProjectIG;
import com.agi.agi_integration_platform.repository.ProjectIGRepository;
import com.agi.agi_integration_platform.service.ProjectIGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectIGServiceImpl implements ProjectIGService {

    @Autowired
    private ProjectIGRepository repository;

    @Override
    public ProjectIG enregistrer(ProjectIG projet) {
        return repository.save(projet);
    }

    @Override
    public Optional<ProjectIG> trouverParId(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<ProjectIG> listerTous() {
        return repository.findAll();
    }

    @Override
    public void supprimer(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<ProjectIG> trouverParStatut(String statut) {
        return repository.findByStatut(statut);
    }

    @Override
    public List<ProjectIG> trouverParUserId(Long userId) {
        return repository.findByBeneficiaireId(userId);
    }

    @Override
    public List<ProjectIG> trouverParConseillerId(Long conseillerId) {
        return repository.findByConseillerId(conseillerId);
    }
}
