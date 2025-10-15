/**package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.Membre;

import com.agi.agi_integration_platform.repository.MembreRepository;
import com.agi.agi_integration_platform.service.MembreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MembreServiceImpl implements MembreService {

    @Autowired
    private MembreRepository membreRepository;

    @Override
    public Membre enregistrer(Membre membre) {
        return membreRepository.save(membre);
    }

    @Override
    public Optional<Membre> trouverParId(Long id) {
        return membreRepository.findById(id);
    }

    @Override
    public Optional<Membre> trouverParEmail(String email) {
        return Optional.ofNullable(membreRepository.findByEmail(email));
    }

    @Override
    public List<Membre> listerTous() {
        return membreRepository.findAll();
    }

    @Override
    public void supprimer(Long id) {
        membreRepository.deleteById(id);
    }
}
**/