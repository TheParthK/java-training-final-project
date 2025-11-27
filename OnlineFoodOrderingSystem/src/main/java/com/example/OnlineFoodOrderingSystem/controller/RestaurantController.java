package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.entity.Restaurant;
import com.example.OnlineFoodOrderingSystem.exception.ResourceNotFoundException;
import com.example.OnlineFoodOrderingSystem.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@Validated
@CrossOrigin(origins = "http://localhost:4200")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    // GET /api/restaurants
    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return restaurantService.getAll();
    }

    // GET /api/restaurants/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id) {
        Restaurant restaurant = restaurantService.getById(id);
        if (restaurant == null) {
            throw new ResourceNotFoundException("Restaurant", "id", id);
        }
        return ResponseEntity.ok(restaurant);
    }

    // POST /api/restaurants
    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(@Valid @RequestBody Restaurant restaurant) {
        Restaurant saved = restaurantService.create(restaurant);
        return ResponseEntity.ok(saved);
    }

    // PUT /api/restaurants/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(@PathVariable Long id,
                                                       @Valid @RequestBody Restaurant restaurant) {
        Restaurant updated = restaurantService.update(id, restaurant);
        if (updated == null) {
            throw new ResourceNotFoundException("Restaurant", "id", id);
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/restaurants/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurant(@PathVariable Long id) {
        Restaurant existing = restaurantService.getById(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Restaurant", "id", id);
        }
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/restaurants/search?cuisine={cuisine}&name={name}
    @GetMapping("/search")
    public List<Restaurant> searchRestaurants(@RequestParam(required = false) String name,
                                              @RequestParam(required = false) String cuisine) {
        if (cuisine != null) {
            return restaurantService.findByCuisine(cuisine);
        } else if (name != null) {
            return restaurantService.searchByName(name);
        } else {
            return restaurantService.getAll();
        }
    }
}
