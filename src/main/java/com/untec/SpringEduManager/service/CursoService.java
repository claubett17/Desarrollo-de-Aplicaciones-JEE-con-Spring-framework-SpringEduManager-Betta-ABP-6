package com.untec.SpringEduManager.service;

import com.untec.SpringEduManager.model.Curso;
import com.untec.SpringEduManager.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepo;

    // Método para listar todos los cursos de la OTEC
    public List<Curso> listarCursos() {
        return cursoRepo.findAll();
    }

    // Método para guardar un nuevo curso
    public void guardarCurso(Curso curso) {
        cursoRepo.save(curso);
    }
    
    public void eliminarCurso(Long id) {
        cursoRepo.deleteById(id);
    }
    
    public Curso buscarPorId(Long id) {
        return cursoRepo.findById(id).orElse(null);
    }
}