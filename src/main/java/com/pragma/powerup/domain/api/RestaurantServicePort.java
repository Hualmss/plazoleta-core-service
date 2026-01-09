package com.pragma.powerup.domain.api;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.model.Restaurant;

import java.util.List;

public interface RestaurantServicePort {

    void saveRestaurant(Restaurant restaurant);

    List<Restaurant> getAllRestaurants(PaginationQuery paginationQuery);
}
