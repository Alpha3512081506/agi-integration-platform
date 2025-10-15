package com.agi.agi_integration_platform.repository;


import com.agi.agi_integration_platform.entities.Evenement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvenementRepository extends JpaRepository<Evenement, Long> {
}

