package com.musicstore.Productosservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.musicstore.Productosservice.model.Marcas;

public interface MarcasRepository extends JpaRepository<Marcas, Long> {

    boolean existsByNombre(String nombre);

}
