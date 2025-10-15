/**package com.agi.agi_integration_platform.bootstrap;

import com.agi.agi_integration_platform.entities.Evenement;

import com.agi.agi_integration_platform.entities.Galerie;
import com.agi.agi_integration_platform.repository.EvenementRepository;
import com.agi.agi_integration_platform.repository.GalerieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@Order(3) // Ensure this runs after DataLoader (1) and ProjectLoader (2)
public class GalerieLoader implements CommandLineRunner {

    private final GalerieRepository galerieRepository;
    private final EvenementRepository evenementRepository; // Inject if you want to link to events

    public GalerieLoader(GalerieRepository galerieRepository, EvenementRepository evenementRepository) {
        this.galerieRepository = galerieRepository;
        this.evenementRepository = evenementRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (galerieRepository.count() == 0) {
            System.out.println("Chargement des données de démarrage pour la Galerie avec images aléatoires...");

            List<Galerie> galeries = new ArrayList<>();

            // Récupérer des événements existants pour associer les images (si EvenementLoader s'est exécuté avant)
            List<Evenement> existingEvents = evenementRepository.findAll();
            Evenement event1 = existingEvents.size() > 0 ? existingEvents.get(0) : null;
            Evenement event2 = existingEvents.size() > 1 ? existingEvents.get(1) : null;
            Evenement event3 = existingEvents.size() > 2 ? existingEvents.get(2) : null;

            // Création de 50 entrées de galerie
            for (int i = 1; i <= 50; i++) {
                String titre = "Moment Capturé " + i;
                String description = "Une belle illustration d'un instant mémorable capturé par notre équipe.";
                LocalDate dateAjout = LocalDate.now().minusDays(50 - i);

                // Génération d'un imagePath aléatoire avec Lorem Picsum
                // Les dimensions peuvent être fixes (ex: 600/400) ou aléatoires dans une plage.
                // Ici, une image aléatoire à chaque fois, avec des dimensions fixes.
                int width = 600;
                int height = 400;
                // 'seed' pour une image unique par itération, ou ID aléatoire pour varier sans seed
                String imagePath = "https://picsum.photos/id/" + (200 + i)  + "/" + width + "/" + height;
                //String imageIllustration = "https://picsum.photos/id/" + (200 + i) + "/800/600";
                // Alternative pour une image vraiment aléatoire sans ID spécifique :
                // String imagePath = "https://picsum.photos/" + width + "/" + height + "?random=" + random.nextInt(10000);


                Evenement associatedEvent = null;
                // Logique pour associer les images à des événements
                if (event1 != null && i % 2 == 0) {
                    associatedEvent = event1; // Lie les images paires à event1
                } else if (event2 != null && i % 3 == 0) {
                    associatedEvent = event2; // Lie les images multiples de 3 à event2
                } else if (event3 != null && i % 5 == 0) {
                    associatedEvent = event3; // Lie les images multiples de 5 à event3
                }


                galeries.add(new Galerie(null, titre, description, imagePath, dateAjout, associatedEvent));
            }

            galerieRepository.saveAll(galeries);
            System.out.println("50 entrées de galerie avec images aléatoires chargées.");
        } else {
            System.out.println("La table Galerie contient déjà des données. Saut du chargement initial.");
        }
    }
}

 **/