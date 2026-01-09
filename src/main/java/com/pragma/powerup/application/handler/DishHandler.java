package com.pragma.powerup.application.handler;

import com.pragma.powerup.application.dto.request.DishRequestDto;
import com.pragma.powerup.application.dto.request.DishUpdateRequestDto;
import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.dto.request.UpdateDishStatusRequestDto;
import com.pragma.powerup.application.dto.response.DishResponseDto;

import java.util.List;

public interface DishHandler {
    void saveDish(DishRequestDto dishRequestDto);
    void updateDish (DishUpdateRequestDto dishUpdateRequestDto);
    void updateDishStatus(UpdateDishStatusRequestDto updateDishStatusRequestDto, long id);
    List<DishResponseDto> getMenuByRestaurant(long restaurantId, String category, PaginationQuery paginationQuery);
}
