package com.pragma.powerup.application.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class OrderResponseDto {
    private long id;
    private String estado;
    private List<OrderItemResponseDto> detalles;

}
