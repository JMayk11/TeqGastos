package com.teqgastos.backend.config;

import com.teqgastos.backend.model.*;
import com.teqgastos.backend.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(
            UsuarioRepository usuarioRepo,
            CategoriaRepository catRepo,
            CentroCostoRepository ccRepo) {
        return args -> {
            if (usuarioRepo.count() == 0) {
                usuarioRepo.save(new UsuarioEntity("Carlos Técnico", "tecnico@teqmed.cl", "12345678", "TECNICO"));
                usuarioRepo.save(new UsuarioEntity("Laura Jefatura", "jefatura@teqmed.cl", "12345678", "JEFATURA"));
                usuarioRepo.save(new UsuarioEntity("Miguel Finanzas", "finanzas@teqmed.cl", "12345678", "FINANZAS"));
                usuarioRepo.save(new UsuarioEntity("Admin Sistema", "admin@teqmed.cl", "12345678", "ADMINISTRADOR"));
            }
            if (catRepo.count() == 0) {
                catRepo.save(new CategoriaCatalogo("Combustible", 50000.0, "$50.000 max / rendición"));
                catRepo.save(new CategoriaCatalogo("Peajes", 15000.0, "$15.000 max / rendición"));
                catRepo.save(new CategoriaCatalogo("Alimentación", 25000.0, "$25.000 max / día"));
                catRepo.save(new CategoriaCatalogo("Alojamiento", 80000.0, "$80.000 max / noche"));
                catRepo.save(new CategoriaCatalogo("Insumos", 100000.0, "$100.000 max autorizable"));
            }
            if (ccRepo.count() == 0) {
                ccRepo.save(new CentroCostoCatalogo("CC-1001 · Gran Concepción"));
                ccRepo.save(new CentroCostoCatalogo("CC-1002 · Macrozona Sur"));
                ccRepo.save(new CentroCostoCatalogo("CC-1003 · Urgencias TEQMED"));
                ccRepo.save(new CentroCostoCatalogo("CC-1004 · Biomédica Central"));
            }
        };
    }
}