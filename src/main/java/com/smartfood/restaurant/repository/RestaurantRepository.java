package com.smartfood.restaurant.repository;

import com.smartfood.restaurant.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, String> {
    boolean existsByOwnerId(String OwnerId);

    Optional<Restaurant> findByIdAndOwnerId(String id, String ownerId);

    List<Restaurant> findAllByActiveTrue();
}
