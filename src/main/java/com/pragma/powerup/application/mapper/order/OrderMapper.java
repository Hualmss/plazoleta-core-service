package com.pragma.powerup.application.mapper.order;

import com.pragma.powerup.application.dto.request.CreateOrderRequestDto;
import com.pragma.powerup.application.dto.request.OrderItemRequestDto;
import com.pragma.powerup.application.dto.request.OrderItemResponseDto;
import com.pragma.powerup.application.dto.request.OrderResponseDto;
import com.pragma.powerup.domain.model.Order;
import com.pragma.powerup.domain.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order toOrder(CreateOrderRequestDto dto);
    List<OrderItem> toOrderItems(List<OrderItemRequestDto> items);


    OrderResponseDto toOrderResponseDto(Order order);
    List<OrderItemResponseDto> toOrderItemResponseDto(List<OrderItem> items);

    @Mapping(source = "plato.nombre", target = "nombre")
    @Mapping(source = "cantidad", target = "cantidad")
    OrderItemResponseDto toOrderItemResponseDto(OrderItem item);

}