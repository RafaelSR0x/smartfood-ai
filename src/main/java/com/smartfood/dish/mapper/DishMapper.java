package com.smartfood.dish.mapper;

import com.smartfood.dish.dto.request.DishRequestDTO;
import com.smartfood.dish.dto.request.DishUpdateRequestDTO;
import com.smartfood.dish.dto.response.DishResponseDTO;
import com.smartfood.dish.entity.Dish;

public class DishMapper {

    public static Dish toEntity(DishRequestDTO dto) {
        return new Dish(
                dto.name(),
                dto.description(),
                dto.price(),
                dto.ingredients(),
                dto.category()
        );
    }

    public static DishResponseDTO toResponseDTO(Dish dish) {
        return new DishResponseDTO(
                dish.getId(),
                dish.getName(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getIngredients(),
                dish.getCategory(),
                dish.getAvailable(),
                dish.getRestaurant().getId()
        );
    }

    public static void updateEntity(
            Dish dish,
            DishUpdateRequestDTO dto
    ) {
        if (dto.name() != null) dish.setName(dto.name());
        if (dto.description() != null) dish.setDescription(dto.description());
        if (dto.price() != null) dish.setPrice(dto.price());
        if (dto.ingredients() != null) dish.setIngredients(dto.ingredients());
        if (dto.category() != null) dish.setCategory(dto.category());

    }
}