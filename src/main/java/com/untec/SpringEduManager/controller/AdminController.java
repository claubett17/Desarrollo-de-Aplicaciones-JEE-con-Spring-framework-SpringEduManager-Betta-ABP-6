package com.untec.SpringEduManager.controller;

import com.untec.SpringEduManager.model.*;
import com.untec.SpringEduManager.repository.*;
import com.untec.SpringEduManager.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private MensajeRepository mensajeRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private RelatorRepository relatorRepository;

    @Autowired
    private EvaluacionRepository evaluacionRepository;

    // --- SECCIÓN: BANDEJA DE ENTRADA ---
    @GetMapping("/bandeja")
    public String verBandeja(Model model) {
        List<Mensaje> mensajes = mensajeRepository.findAllByOrderByFechaEnvioDesc();
        model.addAttribute("mensajes", mensajes);
        return "admin/bandeja";
    }

    // --- SECCIÓN: GESTIÓN DE CURSOS ---
    @GetMapping("/cursos")
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarCursos());
        model.addAttribute("relatores", relatorRepository.findAll()); 
        model.addAttribute("curso", new Curso()); 
        return "admin/cursos";
    }

    @PostMapping("/cursos/guardar")
    public String guardarCurso(@ModelAttribute("curso") Curso curso) {
        cursoService.guardarCurso(curso);
        return "redirect:/admin/cursos";
    }

    @GetMapping("/cursos/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
        return "redirect:/admin/cursos";
    }

    // --- SECCIÓN: GESTIÓN DE ESTUDIANTES ---
    @GetMapping("/estudiantes")
    public String listarEstudiantes(Model model) {
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        model.addAttribute("estudiante", new Estudiante()); 
        return "admin/estudiantes";
    }

    @PostMapping("/estudiantes/guardar")
    public String guardarEstudiante(@ModelAttribute("estudiante") Estudiante estudiante) {
        // Lógica original: Si es nuevo y no tiene clave, se asigna la de defecto
        if (estudiante.getId() == null && (estudiante.getPassword() == null || estudiante.getPassword().isEmpty())) {
            estudiante.setPassword("123456"); 
        }
        // Se guarda el texto tal cual entra, sin transformaciones
        estudianteRepository.save(estudiante);
        return "redirect:/admin/estudiantes";
    }

    @GetMapping("/estudiantes/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Long id) {
        estudianteRepository.deleteById(id);
        return "redirect:/admin/estudiantes";
    }

    // --- SECCIÓN: GESTIÓN DE RELATORES ---
    @GetMapping("/relatores")
    public String listarRelatores(Model model) {
        model.addAttribute("relatores", relatorRepository.findAll());
        model.addAttribute("relator", new Relator()); 
        return "admin/relatores";
    }

    @PostMapping("/relatores/guardar")
    public String guardarRelator(@ModelAttribute("relator") Relator relator) {
        relatorRepository.save(relator);
        return "redirect:/admin/relatores";
    }

    @GetMapping("/relatores/eliminar/{id}")
    public String eliminarRelator(@PathVariable Long id) {
        relatorRepository.deleteById(id);
        return "redirect:/admin/relatores";
    }

    // --- SECCIÓN: GESTIÓN DE EVALUACIONES ---
    @GetMapping("/evaluaciones")
    public String listarEvaluaciones(Model model) {
        model.addAttribute("evaluaciones", evaluacionRepository.findAll());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        model.addAttribute("cursos", cursoService.listarCursos());
        model.addAttribute("nuevaEvaluacion", new Evaluacion()); 
        return "admin/evaluaciones";
    }

    @PostMapping("/evaluaciones/guardar")
    public String guardarEvaluacion(@ModelAttribute("nuevaEvaluacion") Evaluacion evaluacion) {
        evaluacionRepository.save(evaluacion);
        return "redirect:/admin/evaluaciones";
    }

    @GetMapping("/evaluaciones/eliminar/{id}")
    public String eliminarEvaluacion(@PathVariable Long id) {
        evaluacionRepository.deleteById(id);
        return "redirect:/admin/evaluaciones";
    }
}