package com.musicstore.productservice.controller;

import com.musicstore.productservice.model.Marcas;
import com.musicstore.productservice.service.MarcasService;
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
@RequestMapping("/api/marcas")
public class BrandController {

    private final MarcasService marcasService;

    public BrandController(MarcasService marcasService) {
        this.marcasService = marcasService;
    }

    // GET /api/marcas
    @GetMapping
    public ResponseEntity<List<Marcas>> findAll() {
        return ResponseEntity.ok(marcasService.findAll());
    }

    // GET /api/marcas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Marcas> findById(@PathVariable Long id) {
        return marcasService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/marcas
    // Body: { "name": "Fender", "countryOfOrigin": "USA" }
    @PostMapping
    public ResponseEntity<Marcas> save(@RequestBody Marcas marcas) {
        return ResponseEntity.status(HttpStatus.CREATED).body(marcasService.save(marcas));
    }

    // PUT /api/marcas/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Marcas> update(@PathVariable Long id,
                                         @RequestBody Marcas marcas) {
        return ResponseEntity.ok(marcasService.update(id, marcas));
    }

    // DELETE /api/marcas/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        marcasService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
