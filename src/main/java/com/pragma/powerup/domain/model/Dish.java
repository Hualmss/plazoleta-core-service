package com.pragma.powerup.domain.model;

import com.pragma.powerup.infrastructure.out.jpa.entity.RestaurantEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Dish {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Boolean activo;
    private String urlimagen;
    private String categoria;
    private Restaurant restaurante;

    public void updateDetails(String descripcion, double precio){
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public boolean isActive() {
        return Boolean.TRUE.equals(activo);
    }
}
