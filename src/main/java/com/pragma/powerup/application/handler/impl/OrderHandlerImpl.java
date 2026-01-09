package com.pragma.powerup.application.handler.impl;

import com.pragma.powerup.application.dto.request.CreateOrderRequestDto;
import com.pragma.powerup.application.dto.request.OrderResponseDto;
import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.handler.OrderHandler;
import com.pragma.powerup.application.mapper.order.OrderMapper;
import com.pragma.powerup.domain.api.OrderServicePort;
import com.pragma.powerup.domain.genericUtil.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderHandlerImpl implements OrderHandler {

    private final OrderMapper orderMapper;
    private final OrderServicePort orderServicePort;

    @Override
    public void createOrder(CreateOrderRequestDto request) {
        orderServicePort.createOrder(orderMapper.toOrder(request));
    }

    @Override
    public List<OrderResponseDto> getOrders(OrderStatus estado, PaginationQuery paginationQuery) {
        return orderServicePort.getOrders(estado, paginationQuery)
                .stream()
                .map(orderMapper::toOrderResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void assignOrderToEmployee(long orderId) {
        orderServicePort.assignOrderToEmployee(orderId);
    }

    @Override
    public void setOrderAsReady(long orderId) {
        orderServicePort.setOrderAsReady(orderId);
    }
}
