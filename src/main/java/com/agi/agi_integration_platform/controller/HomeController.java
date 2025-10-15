package com.agi.agi_integration_platform.controller;


import com.agi.agi_integration_platform.repository.GalerieRepository;
import com.agi.agi_integration_platform.repository.ImageRepository;
import com.agi.agi_integration_platform.service.AmbassadeService;
import com.agi.agi_integration_platform.service.ArticleService;
import com.agi.agi_integration_platform.service.EvenementService;
//import com.agi.agi_integration_platform.service.GalerieService;
import com.agi.agi_integration_platform.service.impl.GalerieServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    @Autowired
    private final GalerieServiceImpl galerieService;
    @Autowired
    private ArticleService articleService;

    @Autowired
    private EvenementService evenementService;

   // @Autowired
    //private GalerieService galerieService;

    @Autowired
    private AmbassadeService ambassadeService;


    @GetMapping("/")
    public String accueil(Model model) {
        model.addAttribute("articles", articleService.listerTous());
        model.addAttribute("evenements", evenementService.listerTous());
        //model.addAttribute("galeries", galerieService.listerTous());
        model.addAttribute("ambassade", ambassadeService.listerTous());
        model.addAttribute("galeries", galerieService.getAllGaleries());
      //  model.addAttribute("galeries", galerieService.getAllGaleries());
        return "index";
    }


}
