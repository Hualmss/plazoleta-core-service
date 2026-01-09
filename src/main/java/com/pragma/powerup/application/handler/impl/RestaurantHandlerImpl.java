package com.pragma.powerup.application.handler.impl;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.dto.request.RestaurantRequestDto;
import com.pragma.powerup.application.dto.response.RestaurantResponseDto;
import com.pragma.powerup.application.handler.RestaurantHandler;
import com.pragma.powerup.application.mapper.restaurantMapper.RestaurantMapper;
import com.pragma.powerup.domain.api.RestaurantServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantHandlerImpl implements RestaurantHandler {

    private final RestaurantServicePort restaurantServicePort;
    private final RestaurantMapper mapper;

    @Override
    public void saveRestaurant(RestaurantRequestDto restaurantRequestDto) {
        restaurantServicePort.saveRestaurant(mapper.toRestaurant(restaurantRequestDto));
    }

    @Override
    public List<RestaurantResponseDto> getAllRestaurant(PaginationQuery paginationQuery) {
        return restaurantServicePort.getAllRestaurants(paginationQuery)
                .stream()
                .map(mapper::toRestaurantResponse)
                .collect(Collectors.toList());
    }
}
