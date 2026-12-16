package com.teqgastos.backend.repository;
import com.teqgastos.backend.model.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {
    Optional<UsuarioEntity> findByCorreoAndPassword(String correo, String password);
    Optional<UsuarioEntity> findByCorreo(String correo);
}