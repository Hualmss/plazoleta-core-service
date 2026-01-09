package com.pragma.powerup.infrastructure.out.jpa.repository;

import com.pragma.powerup.domain.genericUtil.OrderStatus;
import com.pragma.powerup.infrastructure.out.jpa.entity.OrderEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.util.Collection;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    boolean existsByClientIdAndEstadoIn(
            Long clientId,
            Collection<OrderStatus> estados
    );

    Page<OrderEntity> findByRestaurantIdAndEstado(
            Long restaurantId,
            OrderStatus estado,
            Pageable pageable
    );
}
