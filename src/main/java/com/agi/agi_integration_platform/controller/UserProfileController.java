
package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.entities.UserProfile;
import com.agi.agi_integration_platform.security.AppUser;
import com.agi.agi_integration_platform.service.AppUserService;
import com.agi.agi_integration_platform.service.UserProfileService;
//import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/user-profiles")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class UserProfileController {

    private final UserProfileService userProfileService;
    private final AppUserService appUserService;

    @GetMapping("/list")
    public String listProfiles(Model model) {
        List<UserProfile> profiles = userProfileService.findAll();
        model.addAttribute("profiles", profiles);
        return "userprofile-list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("userProfile", new UserProfile());
        model.addAttribute("allUsers", appUserService.listerTous());
        return "forms/userprofile-form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        UserProfile profile = userProfileService.findById(id).orElseThrow(() -> new RuntimeException("Profil non trouvé"));
        model.addAttribute("userProfile", profile);
        model.addAttribute("users", appUserService.listerTous());
        return "forms/userprofile-form";
    }

    @PostMapping("/save")
    public String saveProfile(@Validated @ModelAttribute("userProfile") UserProfile userProfile,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("users", appUserService.listerTous());
            return "forms/userprofile-form";
        }
        userProfileService.save(userProfile);
        return "redirect:/admin/user-profiles/list?success";
    }

    @GetMapping("/delete/{id}")
    public String deleteProfile(@PathVariable Long id) {
        userProfileService.delete(id);
        return "redirect:/admin/user-profiles/list?deleted";
    }
}
