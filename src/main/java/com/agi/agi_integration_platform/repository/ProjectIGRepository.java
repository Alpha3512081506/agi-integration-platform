package com.agi.agi_integration_platform.repository;

import com.agi.agi_integration_platform.entities.ProjectIG;
import com.agi.agi_integration_platform.security.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectIGRepository extends JpaRepository<ProjectIG, Long> {

    // Projets créés par un utilisateur
    List<ProjectIG> findByCreatedBy(AppUser user);

    // Projets où un conseiller est assigné
    List<ProjectIG> findByConseiller(AppUser conseiller);

    // Projets selon le statut
    List<ProjectIG> findByStatut(String statut);

    List<ProjectIG> findByBeneficiaireId(Long userId);

    List<ProjectIG> findByConseillerId(Long conseillerId);
}
