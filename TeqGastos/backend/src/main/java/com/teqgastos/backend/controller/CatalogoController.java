// Archivo: controller/CatalogoController.java
package com.teqgastos.backend.controller;

import com.teqgastos.backend.model.*;
import com.teqgastos.backend.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/catalogos")
@CrossOrigin(origins = "*")
public class CatalogoController {
    private final CategoriaRepository catRepo;
    private final CentroCostoRepository ccRepo;

    public CatalogoController(CategoriaRepository catRepo, CentroCostoRepository ccRepo) {
        this.catRepo = catRepo;
        this.ccRepo = ccRepo;
    }

    @GetMapping("/categorias")
    public List<CategoriaCatalogo> listarCategorias() {
        return catRepo.findAll();
    }

    @GetMapping("/centros-costo")
    public List<CentroCostoCatalogo> listarCentrosCosto() {
        return ccRepo.findAll();
    }

    @GetMapping("/roles")
    public List<String> listarRoles() {
        return List.of("TECNICO", "JEFATURA", "FINANZAS", "ADMINISTRADOR");
    }
}