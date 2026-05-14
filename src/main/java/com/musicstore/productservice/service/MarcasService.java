package com.musicstore.Productosservice.service;

import com.musicstore.Productosservice.model.Marcas;
import com.musicstore.Productosservice.repository.MarcasRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MarcasService {

    private static final Logger logger =
            LoggerFactory.getLogger(MarcasService.class);

    private final MarcasRepository marcasRepository;

    public MarcasService(MarcasRepository marcasRepository) {
        this.marcasRepository = marcasRepository;
    }

    public List<Marcas> findAll() {
        logger.info("Buscando todas las marcas");
        return marcasRepository.findAll();
    }

    public Optional<Marcas> findById(Long id) {
        logger.info("Buscando marca con id: {}", id);
        return marcasRepository.findById(id);
    }

    public Marcas save(Marcas marcas) {
        if (MarcasRepository.existsByNombre(marcas.getNombre())) {
            throw new RuntimeException("Ya existe una marca con ese nombre: "
                    + marcas.getNombre());
        }
        logger.info("Guardando marca: {}", marcas.getNombre());
        return marcasRepository.save(marcas);
    }

    public Marcas update(Long id, Marcas marcasDetails) {
        Marcas marcas = marcasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Marca no encontrada con id: " + id));
        marcas.setNombre(marcasDetails.getNombre());
        marcas.setPaisOrigen(marcasDetails.getPaisOrigen());
        logger.info("Actualizando marca con id: {}", id);
        return marcasRepository.save(marcas);
    }

    public void delete(Long id) {
        if (!marcasRepository.existsById(id)) {
            throw new RuntimeException(
                    "Marca no encontrada con id: " + id);
        }
        logger.info("Eliminando marca con id: {}", id);
        marcasRepository.deleteById(id);
    }
}