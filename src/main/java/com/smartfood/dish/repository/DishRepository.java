package com.smartfood.dish.repository;

import com.smartfood.dish.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DishRepository extends JpaRepository<Dish, String> {

    List<Dish> findAllByRestaurantId(String restaurantId);

    Optional<Dish> findByIdAndRestaurantId(String id, String restaurantId);

    List<Dish> findAllByRestaurantIdAndAvailableTrue(String restaurantId);
}
