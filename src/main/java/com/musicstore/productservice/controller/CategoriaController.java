package com.musicstore.productservice.controller;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final CategoriaService CategoriaService;

    public CategoriaController(CategoriaService CategoriaService) {
        this.CategoriaService = CategoriaService;
    }

    // GET /api/categorias
    @GetMapping
    public ResponseEntity<List<Categoria>> findAll() {
        List<Categoria> categorias = CategoriaService.findAll();
        return ResponseEntity.ok(categorias);
    }

    // GET /api/categorias/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> findById(@PathVariable Long id) {
        return CategoriaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/categorias
    @PostMapping
    public ResponseEntity<Categoria> save(@RequestBody Categoria Categoria) {
        Categoria saved = CategoriaService.save(Categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/categorias/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> update(@PathVariable Long id,
                                           @RequestBody Categoria Categoria) {
        Categoria updated = CategoriaService.update(id, Categoria);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/categorias/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        CategoriaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

}
