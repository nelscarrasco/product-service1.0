package com.musicstore.productservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.musicstore.productservice.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNombre(String nombre);
}
