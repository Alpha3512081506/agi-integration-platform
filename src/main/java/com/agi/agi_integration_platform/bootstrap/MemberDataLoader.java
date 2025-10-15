/**
package com.agi.agi_integration_platform.bootstrap;

import com.agi.agi_integration_platform.entities.Membre;
import com.agi.agi_integration_platform.repository.MembreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component // Indique à Spring de gérer ce composant
@Order(1)
public class MemberDataLoader implements CommandLineRunner {

    private final MembreRepository membreRepository;

    // Injection du repository via le constructeur
    public MemberDataLoader(MembreRepository membreRepository) {
        this.membreRepository = membreRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Cette méthode sera exécutée au démarrage de l'application

        // Vérifier si la base de données est déjà peuplée pour éviter les doublons
        if (membreRepository.count() == 0) {
            System.out.println("Chargement des données de démarrage pour les membres...");

            List<Membre> membres = new ArrayList<>();

            // 50 enregistrements de membres
            membres.add(new Membre(null, "Dupont", "Jean", "jean.dupont@example.com", "0612345678", "pass123", "Française", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Martin", "Sophie", "sophie.martin@example.com", "0723456789", "azerty", "Belge", "Non-résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Dubois", "Pierre", "pierre.dubois@example.com", "0634567890", "pwd456", "Suisse", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "Lefevre", "Marie", "marie.lefevre@example.com", "0745678901", "securePwd", "Allemande", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Garcia", "Lucas", "lucas.garcia@example.com", "0656789012", "monmdp", "Espagnole", "Non-résident", "BTS", null, null));
            membres.add(new Membre(null, "Petit", "Camille", "camille.petit@example.com", "0767890123", "mdpFacile", "Italienne", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Durand", "Paul", "paul.durand@example.com", "0678901234", "superSec", "Française", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "Leroy", "Emma", "emma.leroy@example.com", "0789012345", "emma123", "Belge", "Non-résident", "Master", null, null));
            membres.add(new Membre(null, "Moreau", "Clara", "clara.moreau@example.com", "0690123456", "clara456", "Suisse", "Résident", "BTS", null, null));
            membres.add(new Membre(null, "Fournier", "Antoine", "antoine.fournier@example.com", "0701234567", "antPass", "Allemande", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Roux", "Chloé", "chloe.roux@example.com", "0611223344", "chloeMdp", "Espagnole", "Non-résident", "Licence", null, null));
            membres.add(new Membre(null, "Lambert", "Louis", "louis.lambert@example.com", "0722334455", "loulou", "Italienne", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Dupuis", "Alice", "alice.dupuis@example.com", "0633445566", "aliz", "Française", "Résident", "BTS", null, null));
            membres.add(new Membre(null, "Michel", "Théo", "theo.michel@example.com", "0744556677", "theoSec", "Belge", "Non-résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Robert", "Julia", "julia.robert@example.com", "0655667788", "juliaPwd", "Suisse", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "Richard", "Nathan", "nathan.richard@example.com", "0766778899", "nathanMdp", "Allemande", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Thomas", "Eva", "eva.thomas@example.com", "0677889900", "evaPass", "Espagnole", "Non-résident", "BTS", null, null));
            membres.add(new Membre(null, "Bernard", "Léa", "lea.bernard@example.com", "0788990011", "leaSecu", "Italienne", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Dubois", "Maxime", "maxime.dubois@example.com", "0699001122", "maxMdp", "Française", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "Bertrand", "Zoé", "zoe.bertrand@example.com", "0700112233", "zoePasse", "Belge", "Non-résident", "Master", null, null));
            membres.add(new Membre(null, "Henry", "Hugo", "hugo.henry@example.com", "0610203040", "hugoSecure", "Suisse", "Résident", "BTS", null, null));
            membres.add(new Membre(null, "Nicolas", "Jade", "jade.nicolas@example.com", "0721324354", "jadePwd", "Allemande", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Roussel", "Arthur", "arthur.roussel@example.com", "0632435465", "arthurMdp", "Espagnole", "Non-résident", "Licence", null, null));
            membres.add(new Membre(null, "Leclerc", "Manon", "manon.leclerc@example.com", "0743546576", "manonPass", "Italienne", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Laurent", "Gabriel", "gabriel.laurent@example.com", "0654657687", "gabrielSec", "Française", "Résident", "BTS", null, null));
            membres.add(new Membre(null, "Simon", "Inès", "ines.simon@example.com", "0765768798", "inesMdp", "Belge", "Non-résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Faure", "Romain", "romain.faure@example.com", "0676879809", "romainP", "Suisse", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "Blanchard", "Sarah", "sarah.blanchard@example.com", "0787980910", "sarahS", "Allemande", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Leroux", "Louis", "louis.leroux@example.com", "0698091021", "louisM", "Espagnole", "Non-résident", "BTS", null, null));
            membres.add(new Membre(null, "Giraud", "Mia", "mia.giraud@example.com", "0709102132", "miaP", "Italienne", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Guérin", "Adam", "adam.guerin@example.com", "0610213243", "adamS", "Française", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "David", "Lina", "lina.david@example.com", "0721324354", "linaM", "Belge", "Non-résident", "Master", null, null));
            membres.add(new Membre(null, "Legrand", "Tom", "tom.legrand@example.com", "0632435465", "tomP", "Suisse", "Résident", "BTS", null, null));
            membres.add(new Membre(null, "Morel", "Jade", "jade.morel@example.com", "0743546576", "jadeS", "Allemande", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Ferrand", "Hugo", "hugo.ferrand@example.com", "0654657687", "hugoM", "Espagnole", "Non-résident", "Licence", null, null));
            membres.add(new Membre(null, "Dupont", "Léa", "lea.dupont@example.com", "0765768798", "leaS", "Française", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Martin", "Alex", "alex.martin@example.com", "0676879809", "alexM", "Belge", "Non-résident", "BTS", null, null));
            membres.add(new Membre(null, "Dubois", "Sofia", "sofia.dubois@example.com", "0787980910", "sofiaP", "Suisse", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Lefevre", "Ethan", "ethan.lefevre@example.com", "0698091021", "ethanS", "Allemande", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "Garcia", "Alice", "alice.garcia@example.com", "0709102132", "aliceM", "Espagnole", "Non-résident", "Master", null, null));
            membres.add(new Membre(null, "Petit", "Louis", "louis.petit@example.com", "0610213243", "louisP", "Italienne", "Résident", "BTS", null, null));
            membres.add(new Membre(null, "Durand", "Chloé", "chloe.durand@example.com", "0721324354", "chloeS", "Française", "Résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Leroy", "Gabriel", "gabriel.leroy@example.com", "0632435465", "gabrielM", "Belge", "Non-résident", "Licence", null, null));
            membres.add(new Membre(null, "Moreau", "Mia", "mia.moreau@example.com", "0743546576", "miaP", "Suisse", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Fournier", "Arthur", "arthur.fournier@example.com", "0654657687", "arthurS", "Allemande", "Résident", "BTS", null, null));
            membres.add(new Membre(null, "Roux", "Emma", "emma.roux@example.com", "0765768798", "emmaM", "Espagnole", "Non-résident", "Doctorat", null, null));
            membres.add(new Membre(null, "Lambert", "Léo", "leo.lambert@example.com", "0676879809", "leoP", "Italienne", "Résident", "Licence", null, null));
            membres.add(new Membre(null, "Dupuis", "Julia", "julia.dupuis@example.com", "0787980910", "juliaS", "Française", "Résident", "Master", null, null));
            membres.add(new Membre(null, "Michel", "Noah", "noah.michel@example.com", "0698091021", "noahM", "Belge", "Non-résident", "BTS", null, null));
            membres.add(new Membre(null, "Robert", "Alice", "alice.robert@example.com", "0709102132", "aliceP", "Suisse", "Résident", "Doctorat", null, null));

            membreRepository.saveAll(membres); // Enregistre tous les membres en une seule transaction
            System.out.println("50 membres ont été chargés.");
        } else {
            System.out.println("La table des membres contient déjà des données. Saut du chargement initial.");
        }
    }
}
**/