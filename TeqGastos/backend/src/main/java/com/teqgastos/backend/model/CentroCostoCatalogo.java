// Archivo: model/CentroCostoCatalogo.java
package com.teqgastos.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "centros_costo")
public class CentroCostoCatalogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String etiqueta;

    public CentroCostoCatalogo() {}
    public CentroCostoCatalogo(String etiqueta) { this.etiqueta = etiqueta; }

    public Integer getId() { return id; }
    public String getEtiqueta() { return etiqueta; }
}