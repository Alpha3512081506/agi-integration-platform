package com.agi.agi_integration_platform.controller;

//import com.agi.agi_integration_platform.service.GalerieService;
import com.agi.agi_integration_platform.entities.Galerie;
import com.agi.agi_integration_platform.entities.Image;
import com.agi.agi_integration_platform.repository.GalerieRepository;
import com.agi.agi_integration_platform.repository.ImageRepository;
import com.agi.agi_integration_platform.service.impl.GalerieServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/galerie")
public class GalerieController {

    private final GalerieServiceImpl galerieService;
    private final GalerieRepository galerieRepository;

    private ImageRepository imageRepository;
    @GetMapping("/")
    public String accueil(Model model) {
        model.addAttribute("galeries", galerieService.getAllGaleries());
        return "index2"; // Nom du fichier Thymeleaf : index.html
    }
    @PostMapping("/add")
    public String ajouterGalerie(@RequestParam("titre") String titre,
                                 @RequestParam("description") String description,
                                 @RequestParam("images") MultipartFile[] images) throws IOException {
        Galerie galerie = new Galerie();
        galerie.setTitre(titre);
        galerie.setDescription(description);

        List<Image> imageList = new ArrayList<>();

        for (MultipartFile file : images) {
            if (!file.isEmpty()) {
                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                Path imagePath = Paths.get("src/main/resources/static/images/galerie/" + fileName);
                Files.createDirectories(imagePath.getParent());
                Files.write(imagePath, file.getBytes());

                Image img = new Image();
                img.setUrl("/images/galerie/" + fileName);
                img.setAlt(file.getOriginalFilename());
                img.setGalerie(galerie);
                imageList.add(img);
            }
        }

        galerie.setImages(imageList);
        galerieService.save(galerie);

        return "redirect:/"; // ou vers une page de confirmation
    }
    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("galerie", new Galerie());
        return "forms/galerie-form"; // Chemin vers ton fichier Thymeleaf
    }
    @GetMapping("/galerie/{id}")
    public String afficherGalerie(@PathVariable Long id, Model model) {
        Galerie galerie = galerieRepository.findById(id).orElseThrow(() -> new RuntimeException("Galerie introuvable"));
        model.addAttribute("galerie", galerie);
        return "/galerie_detail";
    }

}
