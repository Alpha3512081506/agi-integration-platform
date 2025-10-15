package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.Ambassade;
import com.agi.agi_integration_platform.repository.AmbassadeRepository;
import com.agi.agi_integration_platform.service.AmbassadeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class AmbassadeServiceImpl implements AmbassadeService {
    private final AmbassadeRepository ambassadeRepository;
    @Override
    public Ambassade enregistrer(Ambassade ambassade) {
        return null;
    }

    @Override
    public Optional<Ambassade> trouverParId(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Ambassade> listerTous() {
        return ambassadeRepository.findAll();
    }

    @Override
    public void supprimer(Long id) {

    }
}
