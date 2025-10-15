package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.entities.ProjectIG;
import com.agi.agi_integration_platform.security.AppUser;
import com.agi.agi_integration_platform.service.ProjectIGService;
import com.agi.agi_integration_platform.service.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/project")
@PreAuthorize("hasRole('ROLE_ADMIN')") // Seuls les admins peuvent accéder
public class ProjetIGController {

    @Autowired
    private ProjectIGService projetIGService;

    @Autowired
    private AppUserService appUserService;

    // 🔹 Liste tous les projets
    @GetMapping("/list")
    public String listerProjets(Model model) {
        List<ProjectIG> projets = projetIGService.listerTous();
        model.addAttribute("projets", projets);
        return "project-list";
    }

    // 🔹 Formulaire de création
    @GetMapping("/create")
    public String afficherFormulaireCreation(Model model) {
        model.addAttribute("projectIG", new ProjectIG());
        chargerUtilisateurs(model);
        return "forms/projet-form";
    }

    // 🔹 Formulaire de modification
    @GetMapping("/edit/{id}")
    public String afficherFormulaireEdition(@PathVariable Long id, Model model) {
        ProjectIG projet = projetIGService.trouverParId(id).orElse(null);

        if (projet == null) {
            return "redirect:/admin/project/list?notfound";
        }

        model.addAttribute("projectIG", projet);
        chargerUtilisateurs(model);
        return "forms/projet-form";
    }

    // 🔹 Enregistrement (create/update)
    @PostMapping("/save")
    public String enregistrerProjet(@Validated @ModelAttribute("projectIG") ProjectIG projectIG,
                                    BindingResult result, Model model) {
        if (result.hasErrors()) {
            chargerUtilisateurs(model);
            return "forms/projet-form";
        }

        projetIGService.enregistrer(projectIG);
        return "redirect:/admin/project/list?success";
    }

    // 🔹 Suppression
    @GetMapping("/delete/{id}")
    public String supprimerProjet(@PathVariable Long id) {
        if (projetIGService.trouverParId(id).isPresent()) {
            projetIGService.supprimer(id);
            return "redirect:/admin/project/list?deleted";
        }
        return "redirect:/admin/project/list?notfound";
    }

    // 🔸 Méthode utilitaire pour charger les utilisateurs (pour sélection dans le formulaire)
    private void chargerUtilisateurs(Model model) {
        List<AppUser> users = appUserService.listerTous();
        model.addAttribute("users", users); // pour createdBy, conseiller, appUser
    }
}
