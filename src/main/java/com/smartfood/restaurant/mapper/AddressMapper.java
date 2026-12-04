package com.smartfood.restaurant.mapper;

import com.smartfood.restaurant.dto.request.AddressRequestDTO;
import com.smartfood.restaurant.dto.request.AddressUpdateRequestDTO;
import com.smartfood.restaurant.dto.response.AddressResponseDTO;
import com.smartfood.restaurant.entity.Address;

public class AddressMapper {

    public static Address toEntity(AddressRequestDTO dto){
        return new Address(
                null,
                dto.street(),
                dto.number(),
                dto.complement(),
                dto.neighborhood(),
                dto.city(),
                dto.state(),
                dto.zipCode()
        );
    }

    public static AddressResponseDTO toResponseDTO(Address address) {
        return new AddressResponseDTO(
                address.getId(),
                address.getStreet(),
                address.getNumber(),
                address.getComplement(),
                address.getNeighborhood(),
                address.getCity(),
                address.getState(),
                address.getZipCode()
        );
    }

    public static void updateEntity(Address address, AddressUpdateRequestDTO dto) {

        if (dto.street() != null) address.setStreet(dto.street());
        if (dto.number() != null) address.setNumber(dto.number());
        if (dto.complement() != null) address.setComplement(dto.complement());
        if (dto.neighborhood() != null) address.setNeighborhood(dto.neighborhood());
        if (dto.city() != null) address.setCity(dto.city());
        if (dto.state() != null) address.setState(dto.state());
        if (dto.zipCode() != null) address.setZipCode(dto.zipCode());
    }

}
