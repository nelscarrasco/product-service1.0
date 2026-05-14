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
        logger.info("Buscando todos los productos activos");
        return productososRepository.findByActivateTrue();
    }

    public Optional<Productosos> findById(Long id) {
        logger.info("Buscando producto con id: {}", id);
        return productososRepository.findById(id);
    }

    public List<Productosos> findByCategoria(Long categoriaId) {
        logger.info("Buscando productos por categoria id: {}", categoriaId);
        return productososRepository.findByCategoriaId(categoriaId);
    }

    public List<Productosos> findByMarca(Long marcaId) {
        logger.info("Buscando productos por marca id: {}", marcaId);
        return productososRepository.findByMarcasId(marcaId);
    }

    public Productosos save(Productosos producto) {
        if (productososRepository.existsBySku(producto.getSku())) {
            throw new RuntimeException("Ya existe un producto con el SKU: "
                    + producto.getSku());
        }
        Categoria categoria = categoriaRepository.findById(
                producto.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException(
                        "Categoria no encontrada con id: "
                        + producto.getCategoria().getId()));
        Marcas marcas = marcasRepository.findById(
                producto.getMarcas().getId())
                .orElseThrow(() -> new RuntimeException(
                        "Marca no encontrada con id: "
                        + producto.getMarcas().getId()));
        producto.setCategoria(categoria);
        producto.setMarcas(marcas);
        logger.info("Guardando producto: {}", producto.getNombre());
        return productososRepository.save(producto);
    }

    public Productosos update(Long id, Productosos productoDetails) {
        Productosos producto = productososRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Producto no encontrado con id: " + id));
        producto.setNombre(productoDetails.getNombre());
        producto.setDescription(productoDetails.getDescription());
        producto.setPrecio(productoDetails.getPrecio());
        producto.setActivate(productoDetails.getActivate());
        logger.info("Actualizando producto con id: {}", id);
        return productososRepository.save(producto);
    }

    public void delete(Long id) {
        Productosos producto = productososRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Producto no encontrado con id: " + id));
        producto.setActivate(false);
        logger.info("Desactivando producto con id: {}", id);
        productososRepository.save(producto);
    }
}
