package com.agi.agi_integration_platform.security;

import com.agi.agi_integration_platform.entities.Cotisation;
import com.agi.agi_integration_platform.entities.ProjectIG;
import com.agi.agi_integration_platform.entities.UserProfile;
import com.agi.agi_integration_platform.service.AppUserService;
import com.agi.agi_integration_platform.service.CotisationService;
import com.agi.agi_integration_platform.service.ProjectIGService;
import com.agi.agi_integration_platform.service.UserProfileService;
import com.agi.agi_integration_platform.service.impl.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class AppUserController {

    private final AppUserService userService;
    private final UserProfileService userProfileService;
    private final ProjectIGService projetService;
    private final CotisationService cotisationService;

    // 🔹 Liste des utilisateurs
    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.listerTous());
        return "security/users"; // <-- Chemin du template
    }

    // 🔹 Formulaire création utilisateur
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new AppUser());
        model.addAttribute("allRoles", userService.findAllRoles());
        return "security/user-form";
    }

    // 🔹 Formulaire modification utilisateur
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        AppUser user = userService.findUserById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        model.addAttribute("user", user);
        model.addAttribute("allRoles", userService.findAllRoles());
        return "security/user-form";
    }

    // 🔹 Enregistrement (création ou modification)
    @PostMapping({"/create", "/edit"})
    public String saveUser(
            @ModelAttribute AppUser user,
            @RequestParam(required = false) String password,
            @RequestParam(required = false) List<Long> roleIds) {

        if (roleIds == null) {
            roleIds = Collections.emptyList();
        }

        userService.saveUser(user, password, roleIds);
        return "redirect:/admin/users?success";
    }

    @GetMapping("/view/{id}")
    public String viewUser(@PathVariable Long id, Model model) {

        AppUser user = userService.trouverParId(id);
        UserProfile profile = userProfileService.trouverParUser(id);
        List<ProjectIG> projets = projetService.trouverParUserId(id);
        List<Cotisation> cotisations = cotisationService.findByAppUserId(id);

        model.addAttribute("user", user);
        model.addAttribute("profile", profile);
        model.addAttribute("projets", projets);
        model.addAttribute("cotisations", cotisations);
        return "view-user";
    }

}
