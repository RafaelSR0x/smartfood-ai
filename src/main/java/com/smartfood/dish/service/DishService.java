package com.smartfood.dish.service;

import com.smartfood.dish.dto.request.DishRequestDTO;
import com.smartfood.dish.dto.request.DishUpdateRequestDTO;
import com.smartfood.dish.dto.response.DishResponseDTO;
import com.smartfood.dish.entity.Dish;
import com.smartfood.dish.mapper.DishMapper;
import com.smartfood.dish.repository.DishRepository;
import com.smartfood.restaurant.entity.Restaurant;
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
public class DishService {

    @Autowired
    private DishRepository dishRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Transactional
    public DishResponseDTO create(String restaurantId, DishRequestDTO data) {
        User user = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        Restaurant restaurant = restaurantRepository.findByIdAndOwnerId(restaurantId,user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));

        Dish dish = DishMapper.toEntity(data);

        dish.assignRestaurant(restaurant);

        dish.setAvailable(true);

        Dish savedDish = dishRepository.save(dish);

        return DishMapper.toResponseDTO(savedDish);

    }

    @Transactional(readOnly = true)
    public List<DishResponseDTO> findAllDishes(String restaurantId) {
        restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));

        return dishRepository.findAllByRestaurantId(restaurantId).stream().map(DishMapper::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public DishResponseDTO findDishById(String restaurantId, String dishId) {
        restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));

        Dish dish = dishRepository.findByIdAndRestaurantId(dishId, restaurantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Prato não encontrado"));

        return DishMapper.toResponseDTO(dish);
    }

    @Transactional
    public DishResponseDTO updateDish(String restaurantId,String dishId, DishUpdateRequestDTO data){
        User user = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        restaurantRepository.findByIdAndOwnerId(restaurantId, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));

        Dish dish = dishRepository.findByIdAndRestaurantId(dishId, restaurantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Prato não encontrado"));

        DishMapper.updateEntity(dish, data);

        return DishMapper.toResponseDTO(dish);
    }

    @Transactional
    public DishResponseDTO toggleDishAvailability(String restaurantId,String dishId) {
        User user = (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        restaurantRepository.findByIdAndOwnerId(restaurantId, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));

        Dish dish = dishRepository.findByIdAndRestaurantId(dishId, restaurantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Prato não encontrado"));

        dish.toggleAvailability();

        return DishMapper.toResponseDTO(dish);
    }

    @Transactional(readOnly = true)
    public List<DishResponseDTO> findAvailableDishes(String restaurantId) {
        restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurante não encontrado"));

        return dishRepository.findAllByRestaurantIdAndAvailableTrue(restaurantId).stream().map(DishMapper::toResponseDTO).toList();
    }
}
