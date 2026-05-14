package com.musicstore.Productosservice.service;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.musicstore.Productosservice.model.Categoria;
import com.musicstore.Productosservice.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private static final Logger logger = 
        LoggerFactory.getLogger(CategoriaService.class);

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> findAll() {
        logger.info("Buscando todas las categorias");
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> findById(Long id){
        logger.info("Buscando categoria con id: {}", id);
        return categoriaRepository.findById(id);
    }

    public Categoria save(Categoria categoria) {
        if (categoriaRepository.existsByNombre(categoria.getNombre())) {
        throw new RuntimeException("Ya existe una categoria con ese nombre: " 
            + categoria.getNombre());
        }
        logger.info("Guardando categoria: {}", categoria.getNombre());
        return categoriaRepository.save(categoria);

    }

        public Categoria update(Long id, Categoria CategoriaDetails) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Categoria no encontrada con id: " + id));
        categoria.setNombre(CategoriaDetails.getNombre());
        categoria.setDescripcion(CategoriaDetails.getDescripcion());
        logger.info("Actualizando categoria con id: {}", id);
        return categoriaRepository.save(categoria);
    }

    public void delete(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException(
                    "Categoria no encontrada con id: " + id);
        }
        logger.info("Eliminando categoria con id: {}", id);
        categoriaRepository.deleteById(id);
    }
}

