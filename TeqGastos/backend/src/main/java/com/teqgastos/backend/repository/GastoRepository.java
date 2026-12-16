package com.teqgastos.backend.repository;
import com.teqgastos.backend.model.GastoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GastoRepository extends JpaRepository<GastoEntity, Integer> {}