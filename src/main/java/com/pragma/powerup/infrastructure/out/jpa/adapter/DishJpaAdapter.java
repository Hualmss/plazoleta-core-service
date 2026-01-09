package com.pragma.powerup.infrastructure.out.jpa.adapter;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.domain.model.Dish;
import com.pragma.powerup.domain.spi.DishPersistencePort;
import com.pragma.powerup.infrastructure.out.jpa.entity.DishEntity;
import com.pragma.powerup.infrastructure.out.jpa.entity.RestaurantEntity;
import com.pragma.powerup.infrastructure.out.jpa.mapper.dish.DishEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.DishRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

import static com.pragma.powerup.domain.genericUtil.Constants.SORT_BY_NAME;

@AllArgsConstructor
public class DishJpaAdapter implements DishPersistencePort {

    private final DishRepository dishRepository;
    private final DishEntityMapper dishEntityMapper;
    private final EntityManager entityManager;



    @Override
    public void saveDish(Dish dish) {
        RestaurantEntity restaurant =
                entityManager.getReference(RestaurantEntity.class, dish.getRestaurante().getId());
        DishEntity dishEntity = dishEntityMapper.toDishEntity(dish);
        dishEntity.setRestaurante(restaurant);
        dishRepository.save(dishEntity);
    }

    @Override
    public Dish getDishById(long dishId) {
        return dishEntityMapper.toDish(dishRepository.findById(dishId));
    }

    @Override
    public List<Dish> getMenuByRestaurant(long restaurantId, String category, PaginationQuery paginationQuery) {
        Pageable pageable = PageRequest.of(
                paginationQuery.getPage(),
                paginationQuery.getSize(),
                Sort.by(SORT_BY_NAME).ascending());
        Page<DishEntity> dishes =
                (category == null || category.isBlank())
                        ? dishRepository.findByRestauranteId(restaurantId, pageable)
                        : dishRepository.findByRestauranteIdAndCategoria(restaurantId, category, pageable);
        return dishes
                .stream()
                .map(dishEntityMapper::toDish)
                .collect(Collectors.toList());
    }
}

