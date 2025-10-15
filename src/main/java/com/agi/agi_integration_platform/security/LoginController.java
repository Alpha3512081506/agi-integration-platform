package com.agi.agi_integration_platform.security;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "security/login"; // retourne le fichier login.html du dossier templates
    }
}
