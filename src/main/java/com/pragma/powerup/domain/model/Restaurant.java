package com.pragma.powerup.domain.model;

import lombok.Data;

@Data
public class Restaurant {
    private long id;
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;
    private String urlLogo;
    private long idOwner;
}
