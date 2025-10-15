package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.entities.Cotisation;
import com.agi.agi_integration_platform.security.AppUser;
//import com.agi.agi_integration_platform.security.AppUserService;
import com.agi.agi_integration_platform.service.AppUserService;
import com.agi.agi_integration_platform.service.CotisationService;
//import com.agi.agi_integration_platform.services.CotisationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/cotisations")
@RequiredArgsConstructor
public class CotisationController {

    private final CotisationService cotisationService;
    private final com.agi.agi_integration_platform.service.AppUserService appUserService;

    @GetMapping
    public String listCotisations(Model model) {
        model.addAttribute("cotisations", cotisationService.findAll());
        return "cotisation/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("cotisation", new Cotisation());
        model.addAttribute("users", appUserService.listerTous()); // Attention : doit correspondre au nom dans le template
        return "cotisation/form";
    }

    @PostMapping("/save")
    public String saveCotisation(@ModelAttribute Cotisation cotisation) {
        cotisationService.save(cotisation);
        return "redirect:/admin/cotisations";
    }

    @GetMapping("/edit/{id}")
    public String editCotisation(@PathVariable Long id, Model model) {
        Cotisation cotisation = cotisationService.findById(id);
        model.addAttribute("cotisation", cotisation);
        model.addAttribute("users", appUserService.listerTous());
        return "cotisation/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCotisation(@PathVariable Long id) {
        cotisationService.deleteById(id);
        return "redirect:/admin/cotisations";
    }


}
