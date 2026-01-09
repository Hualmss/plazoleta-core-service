package com.pragma.powerup.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DishUpdateRequestDto {
    private Long id;
    private String descripcion;
    private Double precio;
}
