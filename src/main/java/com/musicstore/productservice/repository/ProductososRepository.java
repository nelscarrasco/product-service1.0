package com.musicstore.Productosservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.musicstore.Productosservice.model.Productosos;
import java.util.List;


public interface ProductososRepository extends JpaRepository<Productosos, Long> {

    List<Productosos> findByActivateTrue();
    List<Productosos> findByCategoriaId(Long categoriaId);
    List<Productosos> findByMarcaId(Long marcaid);

    boolean exiexistsBySku(String sku);

}
