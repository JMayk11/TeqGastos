// Archivo: controller/UsuarioController.java
package com.teqgastos.backend.controller;

import com.teqgastos.backend.model.UsuarioEntity;
import com.teqgastos.backend.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {
    private final UsuarioRepository repo;

    public UsuarioController(UsuarioRepository repo) { this.repo = repo; }

    @GetMapping
    public List<UsuarioEntity> listar() { return repo.findAll(); }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody UsuarioEntity usuario) {
        if (repo.findByCorreo(usuario.getCorreo()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "El correo ya está registrado"));
        }
        return ResponseEntity.ok(repo.save(usuario));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        return repo.findByCorreoAndPassword(credenciales.get("correo"), credenciales.get("password"))
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(401).body(Map.of("error", "Credenciales inválidas")));
    }

    @PutMapping("/{id}/rol")
    public ResponseEntity<?> actualizarRol(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        return repo.findById(id).map(u -> {
            u.setRol(body.get("rol"));
            return ResponseEntity.ok(repo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }
}