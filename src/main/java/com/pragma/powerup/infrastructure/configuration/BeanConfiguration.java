package com.pragma.powerup.infrastructure.configuration;

import com.pragma.powerup.domain.api.DishServicePort;
import com.pragma.powerup.domain.api.OrderServicePort;
import com.pragma.powerup.domain.api.RestaurantServicePort;
import com.pragma.powerup.domain.spi.*;
import com.pragma.powerup.domain.usecase.DishCaseUse;
import com.pragma.powerup.domain.usecase.OrderCaseUSe;
import com.pragma.powerup.domain.usecase.RestaurantCaseUse;
import com.pragma.powerup.infrastructure.out.client.feign.RoleFeignAdapter;
import com.pragma.powerup.infrastructure.out.client.feign.RoleFeignClient;
import com.pragma.powerup.infrastructure.out.jpa.adapter.DishJpaAdapter;
import com.pragma.powerup.infrastructure.out.jpa.adapter.OrderJpaAdapter;
import com.pragma.powerup.infrastructure.out.jpa.adapter.RestaurantJpaAdapter;
import com.pragma.powerup.infrastructure.out.jpa.entity.RestaurantEntity;
import com.pragma.powerup.infrastructure.out.jpa.mapper.dish.DishEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.mapper.order.OrderEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.mapper.restaurant.RestaurantEntityMapper;
import com.pragma.powerup.infrastructure.out.jpa.repository.DishRepository;
import com.pragma.powerup.infrastructure.out.jpa.repository.OrderRepository;
import com.pragma.powerup.infrastructure.out.jpa.repository.RestaurantRepository;
import com.pragma.powerup.infrastructure.securityJwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.persistence.EntityManager;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {
    private final RestaurantRepository restaurantRepository;
    private final RestaurantEntityMapper restaurantEntityMapper;
    private final RoleFeignClient roleFeignClient;
    private final DishRepository dishRepository;
    private final DishEntityMapper dishEntityMapper;
    private final EntityManager entityManager;
    private final OrderRepository orderRepository;
    private final OrderEntityMapper orderEntityMapper;

    @Bean
    public RestaurantPersistencePort restaurantPersistencePort(){
        return new RestaurantJpaAdapter(restaurantRepository, restaurantEntityMapper);
    }
    @Bean
    public UserServicePort userServicePort() {
        return new RoleFeignAdapter(roleFeignClient);
    }

    @Bean
    public RestaurantServicePort restaurantServicePort(){
        return  new RestaurantCaseUse(restaurantPersistencePort(),userServicePort());
    }

    @Bean
    public DishPersistencePort dishPersistencePort(){
        return new DishJpaAdapter(dishRepository, dishEntityMapper, entityManager);
    }
    @Bean
    public JwtPort jwtPort(){
        return new JwtUtil();
    }
    @Bean
    public DishServicePort dishServicePort(){
        return new DishCaseUse(dishPersistencePort(), restaurantPersistencePort(), jwtPort());
    }

    @Bean
    public OrderPersistencePort orderPersistencePort(){
        return new OrderJpaAdapter(orderRepository,dishRepository,restaurantRepository, orderEntityMapper,dishEntityMapper);
    }
    @Bean
    public OrderServicePort orderServicePort(){
        return new OrderCaseUSe(jwtPort(),orderPersistencePort(),restaurantPersistencePort(), dishPersistencePort(), userServicePort());
    }

}