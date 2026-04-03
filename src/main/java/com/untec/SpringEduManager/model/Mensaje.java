package com.untec.SpringEduManager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mensajes")
public class Mensaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String asunto;

    @Column(columnDefinition = "TEXT")
    private String contenido;

    private LocalDateTime fechaEnvio;

    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Estudiante remitente;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso cursoRelacionado;

    // --- GETTERS Y SETTERS MANUALES ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public LocalDateTime getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(LocalDateTime fechaEnvio) { this.fechaEnvio = fechaEnvio; }

    public Estudiante getRemitente() { return remitente; }
    public void setRemitente(Estudiante remitente) { this.remitente = remitente; }

    public Curso getCursoRelacionado() { return cursoRelacionado; }
    public void setCursoRelacionado(Curso cursoRelacionado) { this.cursoRelacionado = cursoRelacionado; }
}