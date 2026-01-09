package com.pragma.powerup.domain.model;

import lombok.Data;

@Data
public class UpdateDishModel {
    private Long id;
    private String descripcion;
    private double precio;
}
