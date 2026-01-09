package com.pragma.powerup.domain.api;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.dto.response.DishResponseDto;
import com.pragma.powerup.domain.model.Dish;
import com.pragma.powerup.domain.model.UpdateDishModel;

import java.util.List;

public interface DishServicePort {
    void saveDish(Dish dish);
    void updateDish(UpdateDishModel updateDishModel);
    void updateDishStatus(boolean status, long id);
    List<Dish> getMenuByRestaurant(long restaurantId, String category, PaginationQuery paginationQuery);
}
