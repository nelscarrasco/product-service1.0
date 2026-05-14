package com.musicstore.productservice.service;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.musicstore.productservice.model.Categoria;
import com.musicstore.productservice.model.Marcas;
import com.musicstore.productservice.model.Productosos;
import com.musicstore.productservice.repository.CategoriaRepository;
import com.musicstore.productservice.repository.MarcasRepository;
import com.musicstore.productservice.repository.ProductososRepository;

@Service
public class ProductosoService {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductosoService.class);

    private final ProductososRepository productososRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcasRepository marcasRepository;

    public ProductosoService(ProductososRepository productososRepository,
                             CategoriaRepository categoriaRepository,
                             MarcasRepository marcasRepository) {
        this.productososRepository = productososRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcasRepository = marcasRepository;
    }

    public List<Productosos> findAll() {
        logger.info("Fetching all active products");
        return productososRepository.findByActiveTrue();
    }

    public Optional<Productosos> findById(Long id) {
        logger.info("Fetching product with id: {}", id);
        return productososRepository.findById(id);
    }

    public List<Productosos> findByCategoria(Long categoryId) {
        logger.info("Fetching products by category id: {}", categoryId);
        return productososRepository.findByCategoryId(categoryId);
    }

    public List<Productosos> findByMarca(Long brandId) {
        logger.info("Fetching products by brand id: {}", brandId);
        return productososRepository.findByBrandId(brandId);
    }

    public Productosos save(Productosos producto) {
        if (productososRepository.existsBySku(producto.getSku())) {
            throw new RuntimeException("A product with that SKU already exists: "
                    + producto.getSku());
        }
        Categoria category = categoriaRepository.findById(
                producto.getCategory().getId())
                .orElseThrow(() -> new RuntimeException(
                        "Category not found with id: "
                        + producto.getCategory().getId()));
        Marcas brand = marcasRepository.findById(
                producto.getBrand().getId())
                .orElseThrow(() -> new RuntimeException(
                        "Brand not found with id: "
                        + producto.getBrand().getId()));
        producto.setCategory(category);
        producto.setBrand(brand);
        logger.info("Saving product: {}", producto.getName());
        return productososRepository.save(producto);
    }

    public Productosos update(Long id, Productosos productoDetails) {
        Productosos producto = productososRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found with id: " + id));
        producto.setName(productoDetails.getName());
        producto.setDescription(productoDetails.getDescription());
        producto.setPrice(productoDetails.getPrice());
        producto.setActive(productoDetails.getActive());
        logger.info("Updating product with id: {}", id);
        return productososRepository.save(producto);
    }

    public void delete(Long id) {
        Productosos producto = productososRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found with id: " + id));
        producto.setActive(false);
        logger.info("Deactivating product with id: {}", id);
        productososRepository.save(producto);
    }
}
