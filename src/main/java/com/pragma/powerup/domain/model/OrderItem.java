package com.pragma.powerup.domain.model;

import com.pragma.powerup.infrastructure.out.jpa.entity.DishEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItem {
    private Long platoId;
    private Dish plato;
    private Integer cantidad;
}
