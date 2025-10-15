/**
package com.agi.agi_integration_platform.bootstrap;
 // Vous pouvez le placer dans le même package que DataLoader

import com.agi.agi_integration_platform.entities.Membre;
import com.agi.agi_integration_platform.entities.ProjectIG;
import com.agi.agi_integration_platform.repository.MembreRepository;
import com.agi.agi_integration_platform.repository.ProjectIGRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order; // Pour contrôler l'ordre d'exécution
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Order(2) // Assurez-vous que DataLoader (Order 1 ou non ordré) s'exécute avant
public class ProjectLoader implements CommandLineRunner {

    private final ProjectIGRepository projectIGRepository;
    private final MembreRepository membreRepository; // Pour récupérer des membres existants

    public ProjectLoader(ProjectIGRepository projectIGRepository, MembreRepository membreRepository) {
        this.projectIGRepository = projectIGRepository;
        this.membreRepository = membreRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (projectIGRepository.count() == 0) {
            System.out.println("Chargement des données de démarrage pour les projets...");

            List<ProjectIG> projets = new ArrayList<>();

            // Récupérer quelques membres pour associer les projets
            List<Membre> membres = membreRepository.findAll();
            Membre membre1 = membres.size() > 0 ? membres.get(0) : null; // Jean Dupont
            Membre membre2 = membres.size() > 1 ? membres.get(1) : null; // Sophie Martin
            Membre membre3 = membres.size() > 2 ? membres.get(2) : null; // Pierre Dubois

            // Création de 50 projets fictifs
            for (int i = 1; i <= 50; i++) {
                String nom = "Projet Intégration " + i;
                String description = "Description détaillée du projet " + i + ". Il s'agit d'une initiative pour améliorer les processus.";
                String statut;
                String type;
                Membre membreAssocie;

                if (i % 3 == 0) {
                    statut = "Terminé";
                    type="Formation Professionelle";

                    membreAssocie = membre3;
                } else if (i % 2 == 0) {
                    statut = "En cours";
                    type="Assistance Regrouppement Famille";
                    membreAssocie = membre2;
                } else {
                    statut = "En attente";
                    membreAssocie = membre1;
                    type="Autres Types Assistance";
                }
                    ProjectIG projectIG= new ProjectIG();
                projectIG.setDescription(description);
                projectIG.setTitre(nom);
                projectIG.setStatut(statut);
                projectIG.setMembre(membreAssocie);
                projectIG.setTypeProjet(type);

                projets.add(projectIG);
            }

            projectIGRepository.saveAll(projets);
            System.out.println("50 projets ont été chargés.");
        } else {
            System.out.println("La table des projets contient déjà des données. Saut du chargement initial.");
        }
    }
}

 **/