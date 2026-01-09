package com.pragma.powerup.infrastructure.out.jpa.adapter;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.model.Restaurant;
import com.pragma.powerup.domain.spi.RestaurantPersistencePort;
import com.pragma.powerup.infrastructure.out.jpa.mapper.restaurant.RestaurantEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.RestaurantRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.stream.Collectors;

import static com.pragma.powerup.domain.genericUtil.Constants.SORT_BY_NAME;

@AllArgsConstructor
public class RestaurantJpaAdapter implements RestaurantPersistencePort {

    private final RestaurantRepository repository;
    private final RestaurantEntityMapper mapper;

    @Override
    public void saveRestaurant(Restaurant restaurant) {
        repository.save(mapper.toRestaurantEntity(restaurant));
    }

    @Override
    public List<Restaurant> getAllRestaurants(PaginationQuery paginationQuery) {

        Pageable pageable = PageRequest.of(
                paginationQuery.getPage(),
                paginationQuery.getSize(),
                Sort.by(SORT_BY_NAME).ascending());
        return repository.findAll(pageable)
                .stream()
                .map(mapper::toRestaurant)
                .collect(Collectors.toList());
    }

    @Override
    public Restaurant getRestaurantByOwnerId(long idOwner) {
        return mapper.toRestaurant(repository.findByIdOwner(idOwner));
    }
}
