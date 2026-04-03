package com.untec.SpringEduManager.controller;

import com.untec.SpringEduManager.model.Estudiante;
import com.untec.SpringEduManager.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para cumplir con la Lección 5.
 * Permite la interoperabilidad devolviendo datos en formato JSON.
 */
@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteRestController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    // GET: Listar todos los estudiantes (Prueba esto en Postman o el navegador)
    @GetMapping
    public List<Estudiante> listarTodosRest() {
        return estudianteRepository.findAll();
    }

    // GET: Buscar un estudiante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        return estudianteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Crear un estudiante vía API
    @PostMapping
    public Estudiante crearEstudianteRest(@RequestBody Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    // DELETE: Eliminar vía API
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRest(@PathVariable Long id) {
        estudianteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}