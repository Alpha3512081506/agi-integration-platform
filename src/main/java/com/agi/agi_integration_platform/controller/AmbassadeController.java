package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.service.AmbassadeService;
import com.agi.agi_integration_platform.service.ServiceConsulaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/ambassade")
public class AmbassadeController {

    @Autowired
    private AmbassadeService ambassadeService;

    @Autowired
    private ServiceConsulaireService serviceConsulaireService;

    @GetMapping()
    public String infosAmbassade(Model model) {
        model.addAttribute("infos", ambassadeService.listerTous());
        model.addAttribute("services", serviceConsulaireService.listerTous());
        return "ambassade";
    }
}
