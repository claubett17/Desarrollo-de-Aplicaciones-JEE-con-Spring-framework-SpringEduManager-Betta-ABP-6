package com.untec.SpringEduManager.repository;

import com.untec.SpringEduManager.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    // Al definir este método, Spring Data JPA genera automáticamente:
    // SELECT * FROM estudiantes WHERE email = ?
    Optional<Estudiante> findByEmail(String email);
}