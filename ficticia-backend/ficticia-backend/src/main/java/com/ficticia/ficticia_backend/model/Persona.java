package com.ficticia.ficticia_backend.model;

import jakarta.persistence.*;


@Entity
@Table(name = "personas")

public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre_completo", length = 100, nullable = false)
    private String nombreCompleto;

    @Column(length = 50)
    private String identificacion;

    private Integer edad;
    private String genero;
    private Boolean estado;
    private Boolean maneja;
    private Boolean usa_lentes;
    private Boolean diabetico;
    private String otra_enfermedad;

    //geters y setters

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }

    public Boolean getManeja() { return maneja; }
    public void setManeja(Boolean maneja) { this.maneja = maneja; }

    public Boolean getUsa_lentes() { return usa_lentes; }
    public void setUsa_lentes(Boolean usa_lentes) { this.usa_lentes = usa_lentes; }

    public Boolean getDiabetico() { return diabetico; }
    public void setDiabetico(Boolean diabetico) { this.diabetico = diabetico; }

    public String getOtra_enfermedad() { return otra_enfermedad; }
    public void setOtra_enfermedad(String otra_enfermedad) { this.otra_enfermedad = otra_enfermedad; }
}


