package com.musicstore.Productosservice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "Productosos")
public class Productosos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(columnDefinition = "TEXTO")
    private String description;

    @Column(nullable = false, precision =  10, scale = 2)
    private BigDecimal precio;
    
    @Column(nullable = false, unique = true, length = 40)
    private String sku;

    @ManyToOne
    @JoinColumn(name = "Id_categoria", nullable = false)
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "id_marca", nullable = false)
    private Marcas marcas; 

    @Column(nullable = false)
    private Boolean activate = true; 

    @Column(nullable = false, updatable = false)
    private LocalDateTime createAt = LocalDateTime.now();

    public Productosos() {
    }

    public Productosos(Long id, String nombre, String description, BigDecimal precio, String sku, Categoria categoria,
            Marcas marcas, Boolean activate, LocalDateTime createAt) {
        this.id = id;
        this.nombre = nombre;
        this.description = description;
        this.precio = precio;
        this.sku = sku;
        this.categoria = categoria;
        this.marcas = marcas;
        this.activate = activate;
        this.createAt = createAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Marcas getMarcas() {
        return marcas;
    }

    public void setMarcas(Marcas marcas) {
        this.marcas = marcas;
    }

    public Boolean getActivate() {
        return activate;
    }

    public void setActivate(Boolean activate) {
        this.activate = activate;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
}
