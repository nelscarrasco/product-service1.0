package com.musicstore.Productosservice.service;

import java.util.Locale.Categoria;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.musicstore.Productosservice.model.Marcas;

@Service
public class ProductosoService {
    private static final Logger logger =
            LoggerFactory.getLogger(ProductosService.class);

    private final ProductosRepository  ProductosRepository;
    private final CategoriaRepository CategoriaRepository;
    private final BrandRepository    brandRepository;

    public ProductosService(ProductosRepository ProductosRepository,
                          CategoriaRepository CategoriaRepository,
                          MarcasRepository brandRepository) {
        this.ProductosRepository  = ProductosRepository;
        this.CategoriaRepository = CategoriaRepository;
        this.brandRepository    = brandRepository;
    }

    public List<Productos> findAll() {
        logger.info("Buscando todos los Productosos activos");
        return ProductosRepository.findByActivoTrue();
    }

    public Optional<Productos> findById(Long id) {
        logger.info("Buscando Productoso con id: {}", id);
        return ProductosRepository.findById(id);
    }

    public List<Productos> findByCategoria(Long categoriaId) {
        logger.info("Buscando Productosos por categoria id: {}", categoriaId);
        return ProductosRepository.findByCategoriaId(categoriaId);
    }

    public List<Productos> findByMarca(Long marcaId) {
        logger.info("Buscando Productosos por marca id: {}", marcaId);
        return ProductosRepository.findByMarcaId(marcaId);
    }

    public Productos save(Productos Productos) {
        if (ProductosRepository.existsBySku(Productos.getSku())) {
            throw new RuntimeException("Ya existe un Productoso con el SKU: "
                    + Productos.getSku());
        }
        Categoria categoria = CategoriaRepository.findById(
                Productos.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException(
                        "Categoria no encontrada con id: "
                        + Productos.getCategoria().getId()));
        Brand marca = brandRepository.findById(
                Productos.getMarca().getId())
                .orElseThrow(() -> new RuntimeException(
                        "Marca no encontrada con id: "
                        + Productos.getMarca().getId()));
        Productos.setCategoria(categoria);
        Productos.setMarca(marca);
        logger.info("Guardando Productoso: {}", Productos.getNombre());
        return ProductosRepository.save(Productos);
    }

    public Productos update(Long id, Productos ProductosDetails) {
        Productos Productos = ProductosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Productoso no encontrado con id: " + id));
        Productos.setNombre(ProductosDetails.getNombre());
        Productos.setDescripcion(ProductosDetails.getDescripcion());
        Productos.setPrecio(ProductosDetails.getPrecio());
        Productos.setActivo(ProductosDetails.getActivo());
        logger.info("Actualizando Productoso con id: {}", id);
        return ProductosRepository.save(Productos);
    }

    public void delete(Long id) {
        Productoso Productoso = ProductosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Productoso no encontrado con id: " + id));
        Productos.setActivo(false);
        logger.info("Desactivando Productoso con id: {}", id);
        ProductosRepository.save(Productos);
    }
}

}
