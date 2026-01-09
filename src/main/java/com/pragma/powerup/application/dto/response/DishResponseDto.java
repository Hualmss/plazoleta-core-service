package com.pragma.powerup.application.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DishResponseDto {
    private String nombre;
    private String descripcion;
    private Double precio;
    private String urlimagen;
    private String categoria;
}
