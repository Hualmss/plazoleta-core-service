package com.pragma.powerup.application.handler.impl;

import com.pragma.powerup.application.dto.request.DishRequestDto;
import com.pragma.powerup.application.dto.request.DishUpdateRequestDto;
import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.dto.request.UpdateDishStatusRequestDto;
import com.pragma.powerup.application.dto.response.DishResponseDto;
import com.pragma.powerup.application.handler.DishHandler;
import com.pragma.powerup.application.mapper.dishMapper.DishMapper;
import com.pragma.powerup.domain.api.DishServicePort;
import com.pragma.powerup.domain.api.RestaurantServicePort;
import com.pragma.powerup.domain.model.Dish;
import com.pragma.powerup.domain.model.Restaurant;
import com.pragma.powerup.infrastructure.exception.NoDataFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DishHandlerImpl implements DishHandler {

    private final DishServicePort dishServicePort;
    private final DishMapper dishMapper;

    @Override
    public void saveDish(DishRequestDto dishRequestDto) {
        dishServicePort.saveDish(dishMapper.toDish(dishRequestDto));
    }

    @Override
    public void updateDish(DishUpdateRequestDto dishUpdateRequestDto) {
        dishServicePort.updateDish(dishMapper.toUpdateDish(dishUpdateRequestDto));
    }

    @Override
    public void updateDishStatus(UpdateDishStatusRequestDto updateDishStatusRequestDto, long id) {
        dishServicePort.updateDishStatus(updateDishStatusRequestDto.getActivo(), id);
    }

    @Override
    public List<DishResponseDto> getMenuByRestaurant(long restaurantId, String category, PaginationQuery paginationQuery) {
        return dishServicePort.getMenuByRestaurant(restaurantId, category, paginationQuery)
                .stream()
                .map(dishMapper::toDishResponse)
                .collect(Collectors.toList());
    }
}
