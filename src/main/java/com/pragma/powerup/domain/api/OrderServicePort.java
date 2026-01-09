package com.pragma.powerup.domain.api;

import com.pragma.powerup.application.dto.request.CreateOrderRequestDto;
import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.genericUtil.OrderStatus;
import com.pragma.powerup.domain.model.Order;

import java.util.List;

public interface OrderServicePort {
    void createOrder(Order order);
    List<Order> getOrders(OrderStatus estado, PaginationQuery paginationQuery);
    void assignOrderToEmployee(long orderId);
    void setOrderAsReady(long orderId);

}
