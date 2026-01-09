package com.pragma.powerup.infrastructure.out.jpa.adapter;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.mapper.order.OrderMapper;
import com.pragma.powerup.domain.genericUtil.OrderStatus;
import com.pragma.powerup.domain.model.Order;
import com.pragma.powerup.domain.model.OrderItem;
import com.pragma.powerup.domain.spi.OrderPersistencePort;
import com.pragma.powerup.infrastructure.out.jpa.entity.DishEntity;
import com.pragma.powerup.infrastructure.out.jpa.entity.OrderDetailEntity;
import com.pragma.powerup.infrastructure.out.jpa.entity.OrderEntity;
import com.pragma.powerup.infrastructure.out.jpa.entity.RestaurantEntity;
import com.pragma.powerup.infrastructure.out.jpa.mapper.dish.DishEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.mapper.order.OrderEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.DishRepository;
import com.pragma.powerup.infrastructure.out.jpa.repository.OrderRepository;
import com.pragma.powerup.infrastructure.out.jpa.repository.RestaurantRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.stream.Collectors;

import static com.pragma.powerup.domain.genericUtil.Constants.SORT_BY_NAME;

@AllArgsConstructor
public class OrderJpaAdapter implements OrderPersistencePort {

    private final OrderRepository orderRepository;
    private final DishRepository dishRepository;
    private final RestaurantRepository restaurantRepository;
    private final OrderEntityMapper orderEntityMapper;
    private final DishEntityMapper dishEntityMapper;

    @Override
    public boolean existsByClientIdAndEstadoIn(long clientId, List<OrderStatus> status) {
        return orderRepository.existsByClientIdAndEstadoIn(clientId, status);
    }

    @Override
    public OrderEntity saveOrder(Order order) {
        return orderRepository.save(toEntity(order));
    }

    @Override
    public List<Order> listOrderByRestaurantAndStatus(long restaurantId, OrderStatus status, PaginationQuery paginationQuery) {
        Pageable pageable = PageRequest.of(
                paginationQuery.getPage(),
                paginationQuery.getSize());
        return orderRepository.findByRestaurantIdAndEstado(restaurantId, status, pageable)
                .stream()
                .map(this::toOrder)
                .collect(Collectors.toList());
    }

    @Override
    public Order getOrderById(long orderId) {
        return toOrder(orderRepository.getReferenceById(orderId));
    }

    private OrderDetailEntity toDetailEntity(OrderItem item, OrderEntity pedido) {

        OrderDetailEntity detail = new OrderDetailEntity();
        detail.setPedido(pedido);
        detail.setCantidad(item.getCantidad());
        DishEntity dish =
                dishRepository.getReferenceById(item.getPlatoId());
        detail.setPlato(dish);
        detail.setPrecioUnitario(dish.getPrecio());
        return detail;

    }
    private OrderItem toOrderItem(OrderDetailEntity orderDetailEntity){
        OrderItem orderItem = new OrderItem();
        orderItem.setPlatoId(orderDetailEntity.getPlato().getId());
        orderItem.setCantidad(orderDetailEntity.getCantidad());
        orderItem.setPlato(dishEntityMapper.toDish(orderDetailEntity.getPlato()));
        return orderItem;
    }

    private OrderEntity toEntity(Order order) {

        OrderEntity entity = new OrderEntity();
        entity.setId(order.getId());
        entity.setClientId(order.getClientId());
        entity.setEstado(order.getEstado());
        entity.setIdEmpleado(order.getEmployeeId());
        entity.setPinSeguridad(order.getPinSeguridad());
        System.out.println("RESTAURANTA2: "+order.getRestaurantId());
        RestaurantEntity restaurant =
                restaurantRepository.getReferenceById(order.getRestaurantId());
        entity.setRestaurant(restaurant);

        List<OrderDetailEntity> detalles =
                order.getDetalles().stream()
                        .map(item -> toDetailEntity(item, entity))
                        .collect(Collectors.toList());

        entity.setDetalles(detalles);
        return entity;
    }
    private Order toOrder(OrderEntity orderEntity){
        Order order = new Order();
        order.setId(orderEntity.getId());
        order.setEstado(orderEntity.getEstado());
        order.setClientId(orderEntity.getClientId());
        order.setEmployeeId(orderEntity.getIdEmpleado());
        order.setPinSeguridad(orderEntity.getPinSeguridad());
        order.setRestaurantId(orderEntity.getRestaurant().getId());
        List<OrderItem> detalles = orderEntity.getDetalles()
                .stream()
                .map(this::toOrderItem)
                .collect(Collectors.toList());
        order.setDetalles(detalles);
        return order;
    }



}
