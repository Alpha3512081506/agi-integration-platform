/**
package com.agi.agi_integration_platform.service.impl;


import com.agi.agi_integration_platform.entities.Administrateur;
import com.agi.agi_integration_platform.repository.AdministrateurRepository;
import com.agi.agi_integration_platform.service.AdministrateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class AdministrateurServiceImpl implements AdministrateurService {

    @Autowired
    private AdministrateurRepository administrateurRepository;

    @Override
    public Administrateur enregistrer(Administrateur administrateur) {
        return administrateurRepository.save(administrateur);
    }

    @Override
    public Optional<Administrateur> trouverParId(Long id) {
        return administrateurRepository.findById(id);
    }

    @Override
    public Optional<Administrateur> trouverParEmail(String email) {
        return Optional.ofNullable(administrateurRepository.findByEmail(email));
    }

    @Override
    public List<Administrateur> listerTous() {
        return administrateurRepository.findAll();
    }

    @Override
    public void supprimer(Long id) {
        administrateurRepository.deleteById(id);
    }
}
**/