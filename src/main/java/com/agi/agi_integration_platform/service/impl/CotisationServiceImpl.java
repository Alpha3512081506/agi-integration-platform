package com.agi.agi_integration_platform.service.impl;
import com.agi.agi_integration_platform.entities.Cotisation;
//import com.agi.agi_integration_platform.repositories.CotisationRepository;
import com.agi.agi_integration_platform.repository.CotisationRepository;
import com.agi.agi_integration_platform.service.CotisationService;
//import com.agi.agi_integration_platform.services.CotisationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CotisationServiceImpl implements CotisationService {

    private final com.agi.agi_integration_platform.repository.CotisationRepository cotisationRepository;

    @Override
    public Cotisation save(Cotisation cotisation) {
        return cotisationRepository.save(cotisation);
    }

    @Override
    public List<Cotisation> findAll() {
        return cotisationRepository.findAll();
    }

    @Override
    public Cotisation findById(Long id) {
        return cotisationRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        cotisationRepository.deleteById(id);
    }

    @Override
    public List<Cotisation> findByAppUserId(Long id) {
        return cotisationRepository.findByAppUserId(id);
    }
}
