package com.smartfood.dish.dto.response;

import com.smartfood.dish.entity.enums.DishCategory;

import java.math.BigDecimal;

public record DishResponseDTO(
        String id,
        String name,
        String description,
        BigDecimal price,
        String ingredients,
        DishCategory category,
        Boolean available,
        String RestaurantId

) {
}
