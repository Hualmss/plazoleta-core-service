package com.pragma.powerup.application.mapper.dishMapper;

import com.pragma.powerup.application.dto.request.DishRequestDto;
import com.pragma.powerup.application.dto.request.DishUpdateRequestDto;
import com.pragma.powerup.application.dto.response.DishResponseDto;
import com.pragma.powerup.domain.model.Dish;
import com.pragma.powerup.domain.model.UpdateDishModel;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface DishMapper {
    DishResponseDto toDishResponse(Dish dish);
    Dish toDish(DishRequestDto dishRequestDto);
    UpdateDishModel toUpdateDish(DishUpdateRequestDto dishUpdateRequestDto);

}
