// Archivo: controller/GastoController.java
package com.teqgastos.backend.controller;

import com.teqgastos.backend.model.GastoEntity;
import com.teqgastos.backend.repository.GastoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/gastos")
@CrossOrigin(origins = "*")
public class GastoController {
    private final GastoRepository repo;

    public GastoController(GastoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<GastoEntity> listarTodos() {
        return repo.findAll();
    }

    @PostMapping
    public GastoEntity crearGasto(@RequestBody GastoEntity gasto) {
        gasto.setId(null);
        return repo.save(gasto);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        return repo.findById(id).map(g -> {
            g.setEstado(body.get("estado"));
            return ResponseEntity.ok(repo.save(g));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarGasto(@PathVariable Integer id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}