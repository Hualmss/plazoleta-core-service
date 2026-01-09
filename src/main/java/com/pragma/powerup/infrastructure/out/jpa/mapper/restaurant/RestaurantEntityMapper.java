package com.pragma.powerup.infrastructure.out.jpa.mapper.restaurant;

import com.pragma.powerup.domain.model.OrderItem;
import com.pragma.powerup.domain.model.Restaurant;
import com.pragma.powerup.infrastructure.out.jpa.entity.OrderDetailEntity;
import com.pragma.powerup.infrastructure.out.jpa.entity.RestaurantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface RestaurantEntityMapper {
    RestaurantEntity toRestaurantEntity(Restaurant restaurant);
    Restaurant toRestaurant(RestaurantEntity restaurantEntity);

    //List<OrderDetailEntity> toOrderDetailEntity(List<OrderItem> orderDetail);
    //List<OrderItem> toOrderDetail(List<OrderDetailEntity> orderDetailEntity);
}


