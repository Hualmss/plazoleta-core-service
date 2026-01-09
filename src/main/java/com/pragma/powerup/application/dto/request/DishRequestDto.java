package com.pragma.powerup.application.dto.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DishRequestDto {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private String urlimagen;
    private String categoria;
}
