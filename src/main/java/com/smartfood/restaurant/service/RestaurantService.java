package com.smartfood.restaurant.service;

import com.smartfood.restaurant.dto.request.RestaurantRequestDTO;
import com.smartfood.restaurant.dto.request.RestaurantUpdateRequestDTO;
import com.smartfood.restaurant.dto.response.RestaurantResponseDTO;
import com.smartfood.restaurant.entity.Restaurant;
import com.smartfood.restaurant.mapper.RestaurantMapper;
import com.smartfood.restaurant.repository.RestaurantRepository;
import com.smartfood.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository repository;

    //Metodo para centralizar a busca de um restaurant por ID
    private Restaurant findRestaurantByIdAndUser(String id, User user) {
        return repository.findByIdAndOwnerId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));
    }

    public Restaurant createRestaurant(RestaurantRequestDTO data, User owner) {
        Restaurant restaurant = RestaurantMapper.toEntity(data);

        restaurant.assignOwner(owner);

        return repository.save(restaurant);
    }

    public RestaurantResponseDTO findById(String id) {
        Restaurant restaurant = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));

        return RestaurantMapper.toResponseDTO(restaurant);
    }

    @Transactional(readOnly = true)
    public List<RestaurantResponseDTO> findAll() {
        return repository.findAllByActiveTrue().stream().map(RestaurantMapper::toResponseDTO).toList();
    }

    @Transactional
    public RestaurantResponseDTO update(String id, RestaurantUpdateRequestDTO data) {
        User user = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        Restaurant restaurant = findRestaurantByIdAndUser(id, user);

        RestaurantMapper.updateEntity(restaurant, data);

        return RestaurantMapper.toResponseDTO(restaurant);
    }

    @Transactional
    public RestaurantResponseDTO toggleActive(String id) {
        User user = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        Restaurant restaurant = findRestaurantByIdAndUser(id, user);

        restaurant.setActive(!restaurant.isActive());

        return RestaurantMapper.toResponseDTO(restaurant);
    }


}
