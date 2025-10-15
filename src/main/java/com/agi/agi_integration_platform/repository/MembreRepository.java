/**package com.agi.agi_integration_platform.repository;

import com.agi.agi_integration_platform.entities.Membre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembreRepository extends JpaRepository<Membre, Long> {
    Membre findByEmail(String email);
}
**/