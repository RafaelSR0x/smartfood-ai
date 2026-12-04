package com.smartfood.restaurant.controller;

import com.smartfood.restaurant.dto.request.RestaurantUpdateRequestDTO;
import com.smartfood.restaurant.dto.response.RestaurantResponseDTO;
import com.smartfood.restaurant.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService service;


    @GetMapping("/{id}")
    public ResponseEntity<RestaurantResponseDTO> getRestaurantById(@PathVariable String id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<RestaurantResponseDTO>> getAllRestaurants() {
        return ResponseEntity.ok(service.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurantResponseDTO> putUpdateRestaurant(@PathVariable String id,@RequestBody RestaurantUpdateRequestDTO data) {
        return ResponseEntity.ok(service.update(id, data));
    }

    @PatchMapping("/{id}/toggle-active")
    public ResponseEntity<RestaurantResponseDTO> toggleActive(@PathVariable String id) {
        return ResponseEntity.ok(service.toggleActive(id));
    }
}
