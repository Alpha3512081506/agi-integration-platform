package com.agi.agi_integration_platform.bootstrap;


import com.agi.agi_integration_platform.entities.Evenement;
import com.agi.agi_integration_platform.repository.EvenementRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order; // To control the execution order of loaders
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@Order(1) // Assuming this should run early, perhaps before ProjectLoader (2) and GalerieLoader (3)
public class EvenementLoader implements CommandLineRunner {

    private final EvenementRepository evenementRepository;

    public EvenementLoader(EvenementRepository evenementRepository) {
        this.evenementRepository = evenementRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Check if the database table is already populated to avoid duplicate entries on restart
        if (evenementRepository.count() == 0) {
            System.out.println("Loading initial data for Evenement...");

            List<Evenement> evenements = new ArrayList<>();

            // Create 10 sample event entries
            for (int i = 1; i <= 10; i++) {
                String titre = "Conférence Annuelle AGI " + i;
                String description = "Un événement majeur pour discuter des avancées et des futurs projets d'AGI. Cette édition mettra l'accent sur les innovations de l'année.";
                LocalDate dateEvenement = LocalDate.of(2025, 7, 10).plusMonths(i); // Events spread over months
                String lieu = "Centre de Conférences de Paris";
                String imageUrl = "/images/event_" + i + ".jpg";

                if (i % 2 == 0) {
                    lieu = "Espace Coworking Lyon";
                }
                if (i % 3 == 0) {
                    lieu = "Salle des Fêtes Marseille";
                }

                evenements.add(new Evenement(null, titre, description, dateEvenement, lieu, imageUrl));
            }

            evenementRepository.saveAll(evenements);
            System.out.println("10 événements ont été chargés.");
        } else {
            System.out.println("Evenement table already contains data. Skipping initial loading.");
        }
    }
}