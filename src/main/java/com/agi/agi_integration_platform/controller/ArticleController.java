package com.agi.agi_integration_platform.controller;

import com.agi.agi_integration_platform.entities.Article;
import com.agi.agi_integration_platform.repository.ArticleRepository;
import com.agi.agi_integration_platform.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/admin/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;
    @Autowired
    private  ArticleRepository articleRepository;

    @Value("${upload.dir}")
    private String uploadDir;
    @GetMapping("/actualite")
    public String listeArticles(Model model) {
        model.addAttribute("articles", articleService.listerTous());
        return "actualite";
    }

    @GetMapping("/article/{id}")
    public String detailArticle(@PathVariable Long id, Model model) {
        model.addAttribute("article", articleService.trouverParId(id));
        return "article-detail";
    }

    // Affiche le formulaire
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("article", new Article());
        return "admin/dashboard/add-article"; // ton fichier HTML
    }

    // Gère la soumission du formulaire
    @PostMapping("/add")
    public String addArticle(Article article, MultipartFile image) throws IOException {
        if (!image.isEmpty()) {
            String filename = System.currentTimeMillis() + "_" + StringUtils.cleanPath(image.getOriginalFilename());
            File uploadPath = new File(uploadDir);
            if (!uploadPath.exists()) {
                uploadPath.mkdirs();
            }
            Files.copy(image.getInputStream(), Paths.get(uploadDir).resolve(filename), StandardCopyOption.REPLACE_EXISTING);
            article.setImageIllustration("/uploads/" + filename);
        }

        article.setDatePublication(LocalDate.now());
        articleRepository.save(article);

        return "redirect:/admin/articles/actualite"; // Redirige vers la liste après ajout
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Article article = articleService.trouverParId(id);
        model.addAttribute("article", article);
        return "edit-article"; // à créer dans tes vues
    }
    @PostMapping("/edit/{id}")
    public String updateArticle(@PathVariable Long id, Article updatedArticle, MultipartFile image) throws IOException {
        Article existingArticle = articleService.trouverParId(id);

        // Met à jour les champs de base
        existingArticle.setTitre(updatedArticle.getTitre());
        existingArticle.setContenu(updatedArticle.getContenu());
        existingArticle.setAuteur(updatedArticle.getAuteur());
      //  existingArticle.setCategorie(updatedArticle.getCategorie());
        existingArticle.setDatePublication(LocalDate.now());

        // Si une nouvelle image est fournie
        if (image != null && !image.isEmpty()) {
            String filename = System.currentTimeMillis() + "_" + StringUtils.cleanPath(image.getOriginalFilename());
            File uploadPath = new File(uploadDir);
            if (!uploadPath.exists()) {
                uploadPath.mkdirs();
            }
            Files.copy(image.getInputStream(), Paths.get(uploadDir).resolve(filename), StandardCopyOption.REPLACE_EXISTING);
            existingArticle.setImageIllustration("/uploads/" + filename);
        }

        articleRepository.save(existingArticle);

        return "redirect:/admin/articles/actualite";
    }

}
