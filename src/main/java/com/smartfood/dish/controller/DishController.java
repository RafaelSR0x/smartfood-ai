package com.smartfood.dish.controller;

import com.smartfood.dish.dto.request.DishRequestDTO;
import com.smartfood.dish.dto.request.DishUpdateRequestDTO;
import com.smartfood.dish.dto.response.DishResponseDTO;
import com.smartfood.dish.service.DishService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants/{restaurantId}/dishes")
public class DishController {

    @Autowired
    private DishService service;


    @PostMapping
    public ResponseEntity<DishResponseDTO> createDish(
            @PathVariable String restaurantId,
            @RequestBody @Valid DishRequestDTO data) {

        DishResponseDTO response = service.create(restaurantId, data);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DishResponseDTO>> getAllDishes(@PathVariable String restaurantId) {
        return ResponseEntity.ok(service.findAllDishes(restaurantId));
    }

    @GetMapping("/{dishId}")
    public ResponseEntity<DishResponseDTO> getDishById(
            @PathVariable String restaurantId,
            @PathVariable String dishId){
        return ResponseEntity.ok(service.findDishById(restaurantId, dishId));
    }

        @PatchMapping("/{dishId}")
        public ResponseEntity<DishResponseDTO> updateDish(
                @PathVariable String restaurantId,
                @PathVariable String dishId,
                @RequestBody @Valid DishUpdateRequestDTO data) {
            return ResponseEntity.ok(service.updateDish(restaurantId, dishId, data));
        }

        @PatchMapping("/{dishId}/toggle-availability")
        public ResponseEntity<DishResponseDTO> toggleDishAvailability(
                @PathVariable String restaurantId,
                @PathVariable String dishId
        ) {
        return ResponseEntity.ok(service.toggleDishAvailability(restaurantId, dishId));
        }

        @GetMapping("/available")
        public ResponseEntity<List<DishResponseDTO>> getAvailableDishes(@PathVariable String restaurantId) {
        return ResponseEntity.ok(service.findAvailableDishes(restaurantId));
        }
}
