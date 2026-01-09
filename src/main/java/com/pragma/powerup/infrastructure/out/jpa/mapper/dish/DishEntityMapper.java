package com.pragma.powerup.infrastructure.out.jpa.mapper.dish;

import com.pragma.powerup.domain.model.Dish;
import com.pragma.powerup.infrastructure.out.jpa.entity.DishEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface DishEntityMapper {

    Dish toDish (DishEntity dishEntity);
    DishEntity toDishEntity(Dish dish);
}
