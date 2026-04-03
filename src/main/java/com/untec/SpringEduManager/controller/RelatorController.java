package com.untec.SpringEduManager.controller;

import com.untec.SpringEduManager.model.Relator;
import com.untec.SpringEduManager.repository.RelatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/relatores") // <--- RUTA LIMPIA
public class RelatorController {

    @Autowired
    private RelatorRepository relatorRepository;

    @GetMapping({"", "/"})
    public String listarRelatores(Model model) {
        List<Relator> listaRelatores = relatorRepository.findAll();
        model.addAttribute("relatores", listaRelatores);
        model.addAttribute("relator", new Relator());
        
        // VOLVEMOS AL NOMBRE CORRECTO DE LA VISTA
        return "relatores"; 
    }

    @PostMapping("/guardar")
    public String guardarRelator(@ModelAttribute("relator") Relator relator) {
        relatorRepository.save(relator);
        return "redirect:/relatores";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarRelator(@PathVariable("id") Long id) {
        relatorRepository.deleteById(id);
        return "redirect:/relatores";
    }
}