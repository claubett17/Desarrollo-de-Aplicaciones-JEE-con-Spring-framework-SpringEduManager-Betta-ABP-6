package com.untec.SpringEduManager.repository;

import com.untec.SpringEduManager.model.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MensajeRepository extends JpaRepository<Mensaje, Long> {

    /**
     * Recupera todos los mensajes ordenados por fecha, 
     * dejando los más nuevos al principio para Claudia.
     */
    List<Mensaje> findAllByOrderByFechaEnvioDesc();

    /**
     * Si en el futuro quieres que el alumno vea su propio 
     * historial de mensajes enviados.
     */
    List<Mensaje> findByRemitenteIdOrderByFechaEnvioDesc(Long estudianteId);
}