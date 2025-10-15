package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.entities.ProjectIG;

import java.util.List;
import java.util.Optional;

public interface ProjectIGService {

    ProjectIG enregistrer(ProjectIG projet);

    Optional<ProjectIG> trouverParId(Long id);

    List<ProjectIG> listerTous();

    void supprimer(Long id);

    List<ProjectIG> trouverParStatut(String statut);

    List<ProjectIG> trouverParUserId(Long userId); // AppUser à la place de Membre

    List<ProjectIG> trouverParConseillerId(Long conseillerId);

}
