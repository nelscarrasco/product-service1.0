package com.musicstore.Productosservice.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.musicstore.Productosservice.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNombre(String nombre);

}
