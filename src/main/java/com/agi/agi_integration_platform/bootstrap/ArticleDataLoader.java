package com.agi.agi_integration_platform.bootstrap;

import com.agi.agi_integration_platform.entities.Article;
import com.agi.agi_integration_platform.repository.ArticleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order; // Pour contrôler l'ordre d'exécution
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@Order(5) // Assurez-vous que c'est un ordre approprié après vos autres loaders (ex: Membre, Evenement, Projet, Galerie)
public class ArticleDataLoader implements CommandLineRunner {

    private final ArticleRepository articleRepository;

    public ArticleDataLoader(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si la base de données est déjà peuplée pour éviter les doublons
        if (articleRepository.count() == 0) {
            System.out.println("Chargement des données de démarrage pour les articles...");

            List<Article> articles = new ArrayList<>();

            // 50 enregistrements d'articles
            for (int i = 1; i <= 3; i++) {
                String titre = "L'importance de l'intégration dans le monde moderne - Partie " + i;
                String contenu = "Dans un monde de plus en plus interconnecté, l'intégration des systèmes et des cultures est devenue une nécessité. " +
                        "Cet article explore les défis et les opportunités liés à l'intégration, en mettant en lumière les avantages pour les individus et les organisations. " +
                        "Nous aborderons les aspects technologiques, sociaux et économiques de ce phénomène, en proposant des pistes de réflexion pour un avenir plus harmonieux. " +
                        "La synergie des efforts et la compréhension mutuelle sont les piliers d'une intégration réussie. " +
                        "De nouvelles méthodes d'intégration sont constamment développées, visant à simplifier et à accélérer les processus."; // Contenu plus long pour Column(length=10000)
                String auteur;
                LocalDate datePublication = LocalDate.now().minusDays(50 - i); // Dates rétroactives

                if (i % 3 == 0) {
                    auteur = "Dr. Jean Dupont";
                } else if (i % 2 == 0) {
                    auteur = "Mme. Sophie Martin";
                } else {
                    auteur = "AGI Équipe Rédactionnelle";
                }

                String imageIllustration = "https://picsum.photos/id/" + (200 + i) + "/800/600"; // Example for Articles

                articles.add(new Article(null, titre, contenu, auteur, datePublication, imageIllustration));
            }

            articleRepository.saveAll(articles);
            System.out.println("50 articles ont été chargés.");
        } else {
            System.out.println("La table des articles contient déjà des données. Saut du chargement initial.");
        }
    }
}