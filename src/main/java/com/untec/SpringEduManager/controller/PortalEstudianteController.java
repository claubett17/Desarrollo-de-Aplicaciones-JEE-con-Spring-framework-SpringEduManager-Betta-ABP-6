package com.untec.SpringEduManager.controller;

import com.untec.SpringEduManager.model.Estudiante;
import com.untec.SpringEduManager.model.Curso;
import com.untec.SpringEduManager.repository.EstudianteRepository;
import com.untec.SpringEduManager.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.List;

@Controller
public class PortalEstudianteController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private CursoRepository cursoRepository;

    // --- DASHBOARD ---
    @GetMapping("/estudiante/dashboard")
    public String dashboard(Authentication auth, Model model) {
        return prepararContexto(auth, model, "estudiante/dashboard");
    }

    // --- SOLUCIÓN ERROR 404: VOLVER AL PANEL ---
    // Tu botón en el catálogo/perfil pide "/portal/inicio"
    @GetMapping("/portal/inicio")
    public String volverAlPanel() {
        return "redirect:/estudiante/dashboard";
    }

    // --- PERFIL ---
    @GetMapping("/portal/perfil")
    public String verPerfil(Authentication auth, Model model) {
        return prepararContexto(auth, model, "estudiante/perfil");
    }

    @PostMapping("/portal/perfil/actualizar")
    public String actualizarPerfil(@ModelAttribute("alumno") Estudiante form, Authentication auth) {
        if (auth == null) return "redirect:/login";
        estudianteRepository.findByEmail(auth.getName()).ifPresent(db -> {
            db.setNombre(form.getNombre());
            db.setRut(form.getRut());
            estudianteRepository.save(db);
        });
        return "redirect:/estudiante/dashboard?exitoPerfil=true";
    }

    // --- CATÁLOGO ---
    @GetMapping("/portal/catalogo")
    public String verCatalogo(Authentication auth, Model model) {
        prepararContexto(auth, model, null);
        model.addAttribute("cursos", cursoRepository.findAll());
        return "estudiante/catalogo";
    }

    // --- SOLUCIÓN ERROR 404: INSCRIBIRME AHORA ---
    // Tu botón en catalogo.html pide "/portal/inscribir/{id}" vía POST
    @PostMapping("/portal/inscribir/{id}")
    public String inscribirCurso(@PathVariable("id") Long cursoId, Authentication auth) {
        if (auth == null) return "redirect:/login";
        
        // Aquí iría la lógica de guardar en la tabla intermedia, 
        // por ahora redirigimos al dashboard con éxito para validar el flujo.
        System.out.println("DEBUG: Inscribiendo alumno " + auth.getName() + " al curso ID: " + cursoId);
        
        return "redirect:/estudiante/dashboard?exitoInscripcion=true";
    }

    // --- MÉTODO AUXILIAR DE COHERENCIA ---
    private String prepararContexto(Authentication auth, Model model, String vista) {
        if (auth == null) return "redirect:/login";
        String email = auth.getName();
        Estudiante alumno = estudianteRepository.findByEmail(email).orElse(new Estudiante());
        
        model.addAttribute("alumno", alumno);
        model.addAttribute("misCursos", new ArrayList<>()); 
        model.addAttribute("evaluaciones", new ArrayList<>());
        
        return vista;
    }
}