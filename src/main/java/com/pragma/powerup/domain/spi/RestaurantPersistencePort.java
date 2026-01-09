package com.pragma.powerup.domain.spi;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.model.Restaurant;

import java.util.List;

public interface RestaurantPersistencePort {
    void saveRestaurant(Restaurant restaurant);

    List<Restaurant> getAllRestaurants(PaginationQuery paginationQuery);
    Restaurant getRestaurantByOwnerId(long idOwner);

}
