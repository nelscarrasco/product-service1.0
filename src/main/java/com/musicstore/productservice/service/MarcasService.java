package com.musicstore.productservice.service;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.musicstore.productservice.model.Marcas;
import com.musicstore.productservice.repository.MarcasRepository;

@Service
public class MarcasService {

    private static final Logger logger =
            LoggerFactory.getLogger(MarcasService.class);

    private final MarcasRepository marcasRepository;

    public MarcasService(MarcasRepository marcasRepository) {
        this.marcasRepository = marcasRepository;
    }

    public List<Marcas> findAll() {
        logger.info("Fetching all brands");
        return marcasRepository.findAll();
    }

    public Optional<Marcas> findById(Long id) {
        logger.info("Fetching brand with id: {}", id);
        return marcasRepository.findById(id);
    }

    public Marcas save(Marcas marcas) {
        if (marcasRepository.existsByName(marcas.getName())) {
            throw new RuntimeException("A brand with that name already exists: "
                    + marcas.getName());
        }
        logger.info("Saving brand: {}", marcas.getName());
        return marcasRepository.save(marcas);
    }

    public Marcas update(Long id, Marcas marcasDetails) {
        Marcas marcas = marcasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Brand not found with id: " + id));
        marcas.setName(marcasDetails.getName());
        marcas.setCountryOfOrigin(marcasDetails.getCountryOfOrigin());
        logger.info("Updating brand with id: {}", id);
        return marcasRepository.save(marcas);
    }

    public void delete(Long id) {
        if (!marcasRepository.existsById(id)) {
            throw new RuntimeException("Brand not found with id: " + id);
        }
        logger.info("Deleting brand with id: {}", id);
        marcasRepository.deleteById(id);
    }
}
