package com.musicstore.Productosservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "marcas")
public class Marcas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String nombre;

    @Column(length = 60)
    private String PaisOrigen;

    public Marcas() {}


    public Marcas(String nombre, String PaisOrigen) {
        this.nombre = nombre;
        this.PaisOrigen = PaisOrigen;
    }


    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPaisOrigen() { return PaisOrigen; }


    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPaisOrigen(String PaisOrigen) { this.PaisOrigen = PaisOrigen; }
}

//sdafdsfadsfdasf