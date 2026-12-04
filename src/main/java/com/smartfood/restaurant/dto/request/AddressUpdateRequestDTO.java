package com.smartfood.restaurant.dto.request;

public record AddressUpdateRequestDTO(
        String street,
        String number,
        String complement,
        String neighborhood,
        String city,
        String state,
        String zipCode
) {
}
