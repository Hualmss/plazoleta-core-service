package com.pragma.powerup.application.dto.request;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Getter
@Setter
public class RestaurantRequestDto {

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(
            regexp = "^(?=.*[A-Za-z]).+$",
            message = "El nombre debe contener al menos una letra y no puede ser solo números"
    )
    String nombre;
    @NotBlank(message = "El NIT es obligatorio")
    @Pattern(
            regexp = "^[0-9]+$",
            message = "El NIT debe contener solo números"
    )
    String nit;
    String direccion;
    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(
            regexp = "^\\+?[0-9]{1,13}$",
            message = "El teléfono debe contener solo números, puede iniciar con + y tener máximo 13 caracteres"
    )
    String telefono;
    String urlLogo;
    long idOwner;

}

