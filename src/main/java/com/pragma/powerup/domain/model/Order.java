package com.pragma.powerup.domain.model;

import com.pragma.powerup.application.dto.request.OrderItemRequestDto;
import com.pragma.powerup.domain.genericUtil.OrderStatus;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
public class Order {
    private Long id;
    private Long clientId;
    private long employeeId;
    private Long restaurantId;
    private OrderStatus estado;
    private List<OrderItem> detalles;
    private String pinSeguridad;

}
