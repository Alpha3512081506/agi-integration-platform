package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.entities.Cotisation;
import com.agi.agi_integration_platform.entities.Galerie;

import java.util.List;
import java.util.Optional;

public interface CotisationService {
    Cotisation save(Cotisation cotisation);
    List<Cotisation> findAll();
    Cotisation findById(Long id);
    void deleteById(Long id);
    List<Cotisation> findByAppUserId(Long id);
}