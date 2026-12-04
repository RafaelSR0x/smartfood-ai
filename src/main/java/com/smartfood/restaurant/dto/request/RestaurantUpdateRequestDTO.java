package com.smartfood.restaurant.dto.request;

public record RestaurantUpdateRequestDTO(
        String name,
        String description,
        String phone,
        AddressUpdateRequestDTO address
) {
}
