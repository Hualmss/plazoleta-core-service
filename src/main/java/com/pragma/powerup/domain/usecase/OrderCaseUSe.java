package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.api.OrderServicePort;
import com.pragma.powerup.domain.genericUtil.OrderStatus;
import com.pragma.powerup.domain.genericUtil.PinGenerator;
import com.pragma.powerup.domain.model.Order;
import com.pragma.powerup.domain.model.Restaurant;
import com.pragma.powerup.domain.spi.*;
import com.pragma.powerup.infrastructure.out.jpa.entity.OrderEntity;
import org.springframework.security.core.parameters.P;

import java.util.List;
import java.util.Objects;

import static com.pragma.powerup.domain.genericUtil.PinGenerator.generatePin;

public class OrderCaseUSe implements OrderServicePort {
    private final JwtPort jwtPort;
    private final OrderPersistencePort orderPersistencePort;
    private final RestaurantPersistencePort restaurantPersistencePort;
    private final DishPersistencePort dishPersistencePort;
    private final UserServicePort userServicePort;

    public OrderCaseUSe(JwtPort jwtPort, OrderPersistencePort orderPersistencePort, RestaurantPersistencePort restaurantPersistencePort, DishPersistencePort dishPersistencePort, UserServicePort userServicePort) {
        this.jwtPort = jwtPort;
        this.orderPersistencePort = orderPersistencePort;
        this.restaurantPersistencePort = restaurantPersistencePort;
        this.dishPersistencePort = dishPersistencePort;
        this.userServicePort = userServicePort;
    }

    @Override
    public void createOrder(Order order) {
        long clientId= jwtPort.getUserIdFromToken();
        /*System.out.println("ORDE "+order.getRestaurantId()+ " "+ order.getDetalles().get(0).getPlato());
        System.out.println("ORDE "+order.getRestaurantId()+ " "+ order.getDetalles().get(0).getPlatoId());
        System.out.println(dishPersistencePort.getDishById(order.getDetalles().get(0).getPlatoId()).getRestaurante().getId());
        System.out.println(dishPersistencePort.getDishById(order.getDetalles().get(1).getPlatoId()).getRestaurante().getId());*/
        if(!validateDishesBelongToSameRestaurant(order))
            throw new RuntimeException(
                    "Los platos no pertenecesn al mismo restaurnat"
            );
        validateNoActiveOrders(clientId);
        order.setClientId(clientId);
        order.setEstado(OrderStatus.PENDIENTE);
        orderPersistencePort.saveOrder(order);
    }

    @Override
    public List<Order> getOrders(OrderStatus estado, PaginationQuery paginationQuery) {
        long ownerId = userServicePort.getBossIdByEmployeeId();
        Restaurant restaurant = restaurantPersistencePort.getRestaurantByOwnerId(ownerId);
        return orderPersistencePort
                .listOrderByRestaurantAndStatus(restaurant.getId(),
                        estado,
                        paginationQuery);
    }

    @Override
    public void assignOrderToEmployee(long orderId) {
        long employeeId= jwtPort.getUserIdFromToken();
        Order order = orderPersistencePort.getOrderById(orderId);
        validOrderStatus(order.getEstado());
        order.setEstado(OrderStatus.EN_PREPARACION);
        order.setEmployeeId(employeeId);
        orderPersistencePort.saveOrder(order);
    }

    @Override
    public void setOrderAsReady(long orderId) {
        long employeeId= jwtPort.getUserIdFromToken();
        Order order = orderPersistencePort.getOrderById(orderId);
        System.out.println(order.getClientId());
        System.out.println(order.getEstado());
        validEmployeeAssigned(order, employeeId);
        if (order.getEstado() != OrderStatus.EN_PREPARACION) {
            throw new RuntimeException(
                    "Only pending orders can be assigned"
            );
        }
        order.setEstado(OrderStatus.LISTO);
        order.setPinSeguridad(generatePin());
        orderPersistencePort.saveOrder(order);
        //llamada a servicio de mensage

    }

    public boolean validateDishesBelongToSameRestaurant(Order order){

        return
                order.getDetalles()
                .stream()
                .allMatch(orderItem ->{
                    return Objects.equals(dishPersistencePort.getDishById(orderItem.getPlatoId())
                            .getRestaurante().getId(),
                            order.getRestaurantId());
                        });

    }

    public void validateNoActiveOrders(Long clientId) {

        boolean hasActiveOrders =
                orderPersistencePort.existsByClientIdAndEstadoIn(
                        clientId,
                        List.of(
                                OrderStatus.PENDIENTE,
                                OrderStatus.EN_PREPARACION,
                                OrderStatus.LISTO
                        )
                );
        if (hasActiveOrders) {
            throw new RuntimeException(
                    "El cliente ya tiene un pedido en proceso"
            );
        }
    }
    public void validOrderStatus(OrderStatus status){
        if (status != OrderStatus.PENDIENTE) {
            throw new RuntimeException(
                    "Only pending orders can be assigned"
            );
        }
    }

    public void validEmployeeAssigned(Order order, Long employeeId){
        System.out.println(order.getEmployeeId() + " --- "+employeeId);
        if (!employeeId.equals(order.getEmployeeId())) {
            throw new RuntimeException(
                    "Only the assigned employee can mark the order as ready"
            );
        }
    }

}
