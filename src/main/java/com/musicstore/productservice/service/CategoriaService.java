package com.musicstore.productservice.service;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.musicstore.productservice.model.Categoria;
import com.musicstore.productservice.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private static final Logger logger =
        LoggerFactory.getLogger(CategoriaService.class);

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> findAll() {
        logger.info("Fetching all categories");
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> findById(Long id) {
        logger.info("Fetching category with id: {}", id);
        return categoriaRepository.findById(id);
    }

    public Categoria save(Categoria categoria) {
        if (categoriaRepository.existsByName(categoria.getName())) {
            throw new RuntimeException("A category with that name already exists: "
                + categoria.getName());
        }
        logger.info("Saving category: {}", categoria.getName());
        return categoriaRepository.save(categoria);
    }

    public Categoria update(Long id, Categoria categoriaDetails) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Category not found with id: " + id));
        categoria.setName(categoriaDetails.getName());
        categoria.setDescription(categoriaDetails.getDescription());
        logger.info("Updating category with id: {}", id);
        return categoriaRepository.save(categoria);
    }

    public void delete(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Category not found with id: " + id);
        }
        logger.info("Deleting category with id: {}", id);
        categoriaRepository.deleteById(id);
    }
}
