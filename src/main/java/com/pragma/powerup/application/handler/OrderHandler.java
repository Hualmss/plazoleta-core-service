package com.pragma.powerup.application.handler;

import com.pragma.powerup.application.dto.request.CreateOrderRequestDto;
import com.pragma.powerup.application.dto.request.OrderResponseDto;
import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.genericUtil.OrderStatus;

import java.util.List;

public interface OrderHandler {
    void createOrder(CreateOrderRequestDto request);
    List<OrderResponseDto> getOrders(OrderStatus estado, PaginationQuery paginationQuery);
    void assignOrderToEmployee(long orderId);
    void setOrderAsReady(long orderId);
}
