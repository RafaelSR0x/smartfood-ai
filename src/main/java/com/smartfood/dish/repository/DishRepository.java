package com.smartfood.dish.repository;

import com.smartfood.dish.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DishRepository extends JpaRepository<Dish, String> {
}
