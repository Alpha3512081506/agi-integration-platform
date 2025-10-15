package com.agi.agi_integration_platform.repository;

import com.agi.agi_integration_platform.entities.Cotisation;
import com.agi.agi_integration_platform.security.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CotisationRepository extends JpaRepository<Cotisation, Long> {

    // Trouver toutes les cotisations d'un utilisateur
    List<Cotisation> findByAppUser(AppUser user);

    List<Cotisation> findByAppUserId(Long id);
}
