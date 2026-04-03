package com.untec.SpringEduManager.repository;

import com.untec.SpringEduManager.model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    // Esto permitirá a Claudia ver las notas de un alumno específico en el futuro
    List<Evaluacion> findByEstudianteId(Long estudianteId);
}