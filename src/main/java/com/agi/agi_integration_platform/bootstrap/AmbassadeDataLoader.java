package com.agi.agi_integration_platform.bootstrap;


import com.agi.agi_integration_platform.entities.Ambassade;
import com.agi.agi_integration_platform.repository.AmbassadeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order; // Pour contrôler l'ordre d'exécution
import org.springframework.stereotype.Component;

@Component
@Order(6) // Ordre élevé car il ne dépend pas d'autres données et est une donnée unique.
public class AmbassadeDataLoader implements CommandLineRunner {

    private final AmbassadeRepository ambassadeRepository;

    public AmbassadeDataLoader(AmbassadeRepository ambassadeRepository) {
        this.ambassadeRepository = ambassadeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si la base de données est déjà peuplée pour éviter les doublons
        // Une seule ambassade de Guinée à Rome est attendue, donc on vérifie le count > 0
        if (ambassadeRepository.count() == 0) {
            System.out.println("Chargement des données de l'Ambassade de Guinée à Rome...");

            Ambassade ambassadeGuineeRome = new Ambassade(
                    null, // ID sera généré automatiquement
                    "Ambassade de la République de Guinée à Rome",
                    "Via Lucullo, 8, 00187 Roma RM, Italie",
                    "+39 06 488 4129", // Exemple de numéro de téléphone
                    "ambaguinee.rome@esteri.it", // Exemple d'email
                    "http://www.ambaguinee-roma.it", // Exemple de site web (peut être fictif si non existant)
                    "Lundi - Vendredi: 09:00 - 16:00",
                    "L'Ambassade de la République de Guinée à Rome a pour mission de représenter les intérêts de la Guinée en Italie et de promouvoir les relations diplomatiques, économiques et culturelles entre les deux pays. Elle offre également des services consulaires aux ressortissants guinéens résidant en Italie et aux citoyens italiens souhaitant voyager en Guinée. L'ambassade travaille à renforcer les liens bilatéraux et à soutenir les initiatives de développement en Guinée."
            );

            ambassadeRepository.save(ambassadeGuineeRome);
            System.out.println("Informations de l'Ambassade de Guinée à Rome chargées.");
        } else {
            System.out.println("La table Ambassade contient déjà des données. Saut du chargement initial.");
        }
    }
}