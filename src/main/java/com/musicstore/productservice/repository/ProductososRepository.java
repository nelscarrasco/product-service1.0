package com.musicstore.productservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.musicstore.productservice.model.Productosos;
import java.util.List;

public interface ProductososRepository extends JpaRepository<Productosos, Long> {
    List<Productosos> findByActivateTrue();
    List<Productosos> findByCategoriaId(Long categoriaId);
    List<Productosos> findByMarcasId(Long marcaId);
    boolean existsBySku(String sku);
}
