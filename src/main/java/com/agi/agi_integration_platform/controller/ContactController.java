package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.models.ContactForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactController {

    @GetMapping("/contact")
    public String contactForm(Model model) {
        model.addAttribute("contactForm", new ContactForm());
        return "contact";
    }

    @PostMapping("/contact")
    public String envoyerMessage(@ModelAttribute ContactForm contactForm, Model model) {
        // traiter les données ici (mock pour le test)
        model.addAttribute("messageEnvoye", true);
        return "contact";
    }
}
