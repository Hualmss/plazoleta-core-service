package com.pragma.powerup.infrastructure.out.jpa.repository;

import com.pragma.powerup.infrastructure.out.jpa.entity.DishEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DishRepository extends JpaRepository<DishEntity, Long> {
    DishEntity findById(long dishId);

    Page<DishEntity> findByRestauranteId(
            Long restauranteId,
            Pageable pageable
    );

    Page<DishEntity> findByRestauranteIdAndCategoria(
            Long restauranteId,
            String categoria,
            Pageable pageable
    );
}
