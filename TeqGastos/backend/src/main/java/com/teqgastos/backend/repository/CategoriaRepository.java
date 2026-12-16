package com.teqgastos.backend.repository;
import com.teqgastos.backend.model.CategoriaCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaCatalogo, Integer> {}