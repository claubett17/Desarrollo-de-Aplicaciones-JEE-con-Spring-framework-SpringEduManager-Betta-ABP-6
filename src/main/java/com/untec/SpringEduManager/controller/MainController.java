package com.untec.SpringEduManager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        // Redirige la raíz al login gestionado por el LoginController
        return "redirect:/login";
    }
    
    // EL MÉTODO @GetMapping("/login") HA SIDO ELIMINADO DE AQUÍ
}