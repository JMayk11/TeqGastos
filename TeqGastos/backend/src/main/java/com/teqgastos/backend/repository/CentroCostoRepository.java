package com.teqgastos.backend.repository;
import com.teqgastos.backend.model.CentroCostoCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CentroCostoRepository extends JpaRepository<CentroCostoCatalogo, Integer> {}