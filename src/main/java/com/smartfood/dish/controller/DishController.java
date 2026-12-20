package com.smartfood.dish.controller;

import com.smartfood.dish.dto.request.DishRequestDTO;
import com.smartfood.dish.dto.response.DishResponseDTO;
import com.smartfood.dish.service.DishService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class DishController {

    @Autowired
    private DishService service;


    @PostMapping("/{restaurantId}/dishes")
    public ResponseEntity<DishResponseDTO> createDish(@PathVariable String restaurantId, @RequestBody @Valid DishRequestDTO data) {

        DishResponseDTO response = service.create(restaurantId, data);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{restaurantId}/dishes")
    public ResponseEntity<List<DishResponseDTO>> getAllDishes(@PathVariable String restaurantId) {
        return ResponseEntity.ok(service.findAllDishes(restaurantId));
    }

    @GetMapping("/{restaurantId}/dishes/{dishId}")
    public ResponseEntity<DishResponseDTO> getDishById(@PathVariable String restaurantId, @PathVariable String dishId){
        return ResponseEntity.ok(service.findDishById(restaurantId, dishId));
    }
}
