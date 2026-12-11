package com.smartfood.dish.dto.request;

import com.smartfood.dish.entity.enums.DishCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DishRequestDTO(
        @NotBlank
        @Size(max = 100)
        String name,

        @Size(max = 500)
        String description,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal price,

        @Size(max = 1000)
        String ingredients,

        @NotNull
        DishCategory category
) {
}
