package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.api.RestaurantServicePort;
import com.pragma.powerup.domain.model.Restaurant;
import com.pragma.powerup.domain.spi.RestaurantPersistencePort;
import com.pragma.powerup.domain.spi.UserServicePort;
import com.pragma.powerup.infrastructure.exception.InvalidDataException;

import java.util.List;

import static com.pragma.powerup.domain.genericUtil.Constants.ROL_OWNER_IDENTIFIER;

public class RestaurantCaseUse implements RestaurantServicePort {

    private final RestaurantPersistencePort restaurantPersistencePort;
    private final UserServicePort userServicePort;

    public RestaurantCaseUse(RestaurantPersistencePort restaurantPersistencePort, UserServicePort userServicePort) {
        this.restaurantPersistencePort = restaurantPersistencePort;
        this.userServicePort = userServicePort;
    }

    @Override
    public void saveRestaurant(Restaurant restaurant) {
        if(userServicePort.getRoleById(restaurant.getIdOwner()).getRol().equalsIgnoreCase(ROL_OWNER_IDENTIFIER))
            restaurantPersistencePort.saveRestaurant(restaurant);
        else
            throw new InvalidDataException();
    }

    @Override
    public List<Restaurant> getAllRestaurants(PaginationQuery paginationQuery) {
        return restaurantPersistencePort.getAllRestaurants(paginationQuery);
    }
}
