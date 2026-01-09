package com.pragma.powerup.domain.spi;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.genericUtil.OrderStatus;
import com.pragma.powerup.domain.model.Order;
import com.pragma.powerup.infrastructure.out.jpa.entity.OrderEntity;

import java.util.List;

public interface OrderPersistencePort {
    boolean existsByClientIdAndEstadoIn(long clientId, List<OrderStatus> status);
    OrderEntity saveOrder(Order Order);
    List<Order> listOrderByRestaurantAndStatus(long restaurantId, OrderStatus status, PaginationQuery paginationQuery);
    Order getOrderById (long orderId);

}
