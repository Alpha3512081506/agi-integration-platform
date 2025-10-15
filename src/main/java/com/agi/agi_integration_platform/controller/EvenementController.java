package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.service.EvenementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EvenementController {

    @Autowired
    private EvenementService evenementService;

    @GetMapping("/evenements")
    public String listerEvenements(Model model) {
        model.addAttribute("evenements", evenementService.listerTous());
        return "evenements";
    }
}
