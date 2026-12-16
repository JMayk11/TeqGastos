// Archivo: model/CategoriaCatalogo.java
package com.teqgastos.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categorias")
public class CategoriaCatalogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private Double topeMaximo;
    private String descripcionTope;

    public CategoriaCatalogo() {}
    public CategoriaCatalogo(String nombre, Double topeMaximo, String descripcionTope) {
        this.nombre = nombre;
        this.topeMaximo = topeMaximo;
        this.descripcionTope = descripcionTope;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public Double getTopeMaximo() { return topeMaximo; }
    public String getDescripcionTope() { return descripcionTope; }
}