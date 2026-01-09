package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.application.dto.request.PaginationQuery;
import com.pragma.powerup.application.dto.response.DishResponseDto;
import com.pragma.powerup.domain.api.DishServicePort;
import com.pragma.powerup.domain.model.Dish;
import com.pragma.powerup.domain.model.Restaurant;
import com.pragma.powerup.domain.model.UpdateDishModel;
import com.pragma.powerup.domain.spi.DishPersistencePort;
import com.pragma.powerup.domain.spi.JwtPort;
import com.pragma.powerup.domain.spi.RestaurantPersistencePort;

import java.util.List;
import java.util.stream.Collectors;

public class DishCaseUse implements DishServicePort {

    private final DishPersistencePort dishPersistencePort;
    private final RestaurantPersistencePort restaurantPersistencePort;
    private final JwtPort jwtPort;

    public DishCaseUse(DishPersistencePort dishPersistencePort, RestaurantPersistencePort restaurantPersistencePort, JwtPort jwtPort) {
        this.dishPersistencePort = dishPersistencePort;
        this.restaurantPersistencePort = restaurantPersistencePort;
        this.jwtPort = jwtPort;
    }

    @Override
    public void saveDish(Dish dish) {
        long ownerId = jwtPort.getUserIdFromToken();
        Restaurant restaurant = restaurantPersistencePort.getRestaurantByOwnerId(ownerId);
        dish.setRestaurante(restaurant);
        setActiveDish(dish);
        dishPersistencePort.saveDish(dish);
    }

    @Override
    public void updateDish(UpdateDishModel updateDishModel) {
        Dish dishToUpdate =
                getAuthorizedDish(updateDishModel.getId());

        dishToUpdate.updateDetails(
                updateDishModel.getDescripcion(),
                updateDishModel.getPrecio()
        );
        dishPersistencePort.saveDish(dishToUpdate);
    }

    @Override
    public void updateDishStatus(boolean status, long dishId) {
        Dish dishToUpdate =
                getAuthorizedDish(dishId);
        dishToUpdate.setActivo(status);
        dishPersistencePort.saveDish(dishToUpdate);
    }

    @Override
    public List<Dish> getMenuByRestaurant(long restaurantId, String category, PaginationQuery paginationQuery) {
        return dishPersistencePort.getMenuByRestaurant(restaurantId,category,paginationQuery)
                .stream()
                .filter(Dish::isActive)
                .collect(Collectors.toList());
    }

    private void setActiveDish(Dish dish){
        dish.setActivo(true);
    }
    private boolean belongsToRestaurant(long ownerId, long restaurantOwnerId){
        return ownerId==restaurantOwnerId;
    }

    private Dish getAuthorizedDish(Long dishId) {
        long ownerId = jwtPort.getUserIdFromToken();
        Restaurant restaurant =
                restaurantPersistencePort.getRestaurantByOwnerId(ownerId);
        Dish dish = dishPersistencePort.getDishById(dishId);

        if (!belongsToRestaurant(
                dish.getRestaurante().getId(),
                restaurant.getId())) {
            throw new RuntimeException("Owner not allowed to modify this dish");
        }

        return dish;
    }
}
