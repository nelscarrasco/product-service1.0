package com.musicstore.productservice.controller;

import com.musicstore.productservice.model.Productosos;
import com.musicstore.productservice.service.ProductosoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductController {

    private final ProductosoService productosoService;

    public ProductController(ProductosoService productosoService) {
        this.productosoService = productosoService;
    }

    // GET /api/productos
    @GetMapping
    public ResponseEntity<List<Productosos>> findAll() {
        return ResponseEntity.ok(productosoService.findAll());
    }

    // GET /api/productos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Productosos> findById(@PathVariable Long id) {
        return productosoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/productos/categoria/{categoryId}
    @GetMapping("/categoria/{categoryId}")
    public ResponseEntity<List<Productosos>> findByCategoria(@PathVariable Long categoryId) {
        return ResponseEntity.ok(productosoService.findByCategoria(categoryId));
    }

    // GET /api/productos/marca/{brandId}
    @GetMapping("/marca/{brandId}")
    public ResponseEntity<List<Productosos>> findByMarca(@PathVariable Long brandId) {
        return ResponseEntity.ok(productosoService.findByMarca(brandId));
    }

    // POST /api/productos
    // Body: { "name": "Stratocaster", "description": "...", "price": 999.99,
    //         "sku": "FEN-STRAT-001", "category": {"id": 1}, "brand": {"id": 1} }
    @PostMapping
    public ResponseEntity<Productosos> save(@RequestBody Productosos producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productosoService.save(producto));
    }

    // PUT /api/productos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Productosos> update(@PathVariable Long id,
                                              @RequestBody Productosos producto) {
        return ResponseEntity.ok(productosoService.update(id, producto));
    }

    // DELETE /api/productos/{id}  (logical delete — sets active = false)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productosoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
