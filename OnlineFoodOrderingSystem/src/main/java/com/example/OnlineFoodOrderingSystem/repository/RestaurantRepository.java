package com.example.OnlineFoodOrderingSystem.repository;


import com.example.OnlineFoodOrderingSystem.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    // Find by cuisine (partial match)
    List<Restaurant> findByCuisineContainingIgnoreCase(String cuisine);

    // Search restaurants by name (partial)
    List<Restaurant> findByNameContainingIgnoreCase(String name);
}
