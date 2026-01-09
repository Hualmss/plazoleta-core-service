package com.pragma.powerup.domain.spi;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.dto.response.DishResponseDto;
import com.pragma.powerup.domain.model.Dish;

import java.util.List;

public interface DishPersistencePort {
    void saveDish(Dish dish);
    Dish getDishById(long dishId);
    List<Dish> getMenuByRestaurant(long restaurantId, String category, PaginationQuery paginationQuery);
}
