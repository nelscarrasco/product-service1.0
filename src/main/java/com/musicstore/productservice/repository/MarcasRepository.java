package com.musicstore.productservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.musicstore.productservice.model.Marcas;

public interface MarcasRepository extends JpaRepository<Marcas, Long> {
    boolean existsByNombre(String nombre);
}
