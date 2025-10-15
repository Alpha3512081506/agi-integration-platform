/**
        package com.agi.agi_integration_platform.bootstrap;

import com.agi.agi_integration_platform.entities.Article;
import com.agi.agi_integration_platform.entities.Membre;
import  com.agi.agi_integration_platform.entities.ProjectIG;
import com.agi.agi_integration_platform.entities.Galerie;
import com.agi.agi_integration_platform.repository.ArticleRepository;
import com.agi.agi_integration_platform.repository.GalerieRepository;
import com.agi.agi_integration_platform.repository.ProjectIGRepository;
import com.agi.agi_integration_platform.service.GalerieService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ArticleRepository articleRepository;
    private final GalerieRepository galerieRepository;
    private final ProjectIGRepository projectIGRepository;



    @Override
    public void run(String... args) {
        if (articleRepository.count() == 0) {
            Article article1 = new Article();
            article1.setTitre("Bienvenue à AGI Piemonte");
            article1.setContenu("Notre mission est de renforcer l'intégration des Guinéens et Italiens en Piémont.");
            article1.setAuteur("Admin");
            article1.setDatePublication(LocalDate.now());
            article1.setImageIllustration("images/agi_welcome.jpg");

            Article article2 = new Article();
            article2.setTitre("Nouvelle plateforme en ligne");
            article2.setContenu("Découvrez notre nouveau site conçu pour mieux servir la communauté.");
            article2.setAuteur("Webmaster");
            article2.setDatePublication(LocalDate.now());
            article2.setImageIllustration("images/platform.jpg");

            articleRepository.save(article1);
            articleRepository.save(article2);

            Galerie galerie1 = new Galerie();
            galerie1.setTitre("Fête de l'Indépendance 2024");
            galerie1.setDescription("Photos de la célébration de l'indépendance de la Guinée à Turin.");
            galerie1.setImagePath("galerie/independance2024.jpg");

            Galerie galerie2 = new Galerie();
            galerie2.setTitre("Rencontre Culturelle");
            galerie2.setDescription("Moment de partage entre générations guinéennes et italiennes.");
            galerie2.setImagePath("galerie/culture.jpg");

            galerieRepository.save(galerie1);
            galerieRepository.save(galerie2);


            ProjectIG projet1 = new ProjectIG();
            projet1.setTitre("Formation en couture");
            projet1.setDescription("Formation professionnelle en couture pour jeunes femmes.");
           // projet1.setBeneficiaire("Fatoumata Diallo");
            projet1.setTypeProjet("Formation");
            projet1.setStatut("En cours");
            projet1.setDateDebut(LocalDate.now().minusMonths(1));
            projet1.setDateFinPrevue (LocalDate.now().plusMonths(5));

            ProjectIG projet2 = new ProjectIG();

            projet2.setDescription("Accompagnement dans les démarches de regroupement familial.");
            projet2.setTitre("Abdoulaye Bah");
            projet2.setStatut("Terminé");
            projet2.setDateDebut(LocalDate.of(2023, 10, 1));
            projet2.setDateFinPrevue(LocalDate.of(2024, 4, 1));

            projectIGRepository.save(projet1);
            projectIGRepository.save(projet2);
            Membre membre1 = new Membre();


        }
    }
}
**/