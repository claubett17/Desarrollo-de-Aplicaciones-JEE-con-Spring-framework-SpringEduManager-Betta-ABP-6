package com.untec.SpringEduManager.model;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String codigo;
    private Integer horas;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaInicio;
    
    private Integer totalInscritos;

    // CAMBIO: De boolean enVigencia a String estado para soportar 
    // "Por Iniciar", "Iniciado" y "Concluido"
    private String estado;

    @ManyToOne
    @JoinColumn(name = "relator_id") 
    private Relator relator;

    @ManyToMany(mappedBy = "cursos")
    private List<Estudiante> estudiantes;

    public Curso() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public Integer getHoras() { return horas; }
    public void setHoras(Integer horas) { this.horas = horas; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public Integer getTotalInscritos() { return totalInscritos; }
    public void setTotalInscritos(Integer totalInscritos) { this.totalInscritos = totalInscritos; }

    // Nuevo Getter y Setter para el Estado de Betta
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Relator getRelator() { return relator; }
    public void setRelator(Relator relator) { this.relator = relator; }

    public List<Estudiante> getEstudiantes() { return estudiantes; }
    public void setEstudiantes(List<Estudiante> estudiantes) { this.estudiantes = estudiantes; }
}