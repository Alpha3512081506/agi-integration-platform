package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.Galerie;

import com.agi.agi_integration_platform.repository.GalerieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class GalerieServiceImpl  {


    private final GalerieRepository galerieRepository;



    public List<Galerie> getAllGaleries() {
        return galerieRepository.findAll();
    }
    public void save(Galerie galerie) {
        galerieRepository.save(galerie);
    }
}
