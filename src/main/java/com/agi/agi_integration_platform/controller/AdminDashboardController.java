package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.service.AmbassadeService;
import com.agi.agi_integration_platform.service.ArticleService;
//import com.agi.agi_integration_platform.service.GalerieService;
import com.agi.agi_integration_platform.service.ProjectIGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @Autowired private ArticleService articleService;
    @Autowired private ProjectIGService serviceService;
    //@Autowired private GalerieService galerieService;
    @Autowired
    private AmbassadeService ambassadeService;

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("articleCount", articleService.listerTous().size());
        model.addAttribute("serviceCount", serviceService.listerTous().size());
      //  model.addAttribute("imageCount", galerieService.listerTous().size());
        model.addAttribute("ambassadeCount", ambassadeService.listerTous().size());
        return "admin/dashboard/dashboard";
    }
}
