package com.example.OnlineFoodOrderingSystem.repository;


import com.example.OnlineFoodOrderingSystem.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    // List all items for a restaurant
    List<MenuItem> findByRestaurantId(Long restaurantId);

    // Search by name (partial, case-insensitive)
    List<MenuItem> findByNameContainingIgnoreCase(String name);

    // Filter veg / non-veg
    List<MenuItem> findByVeg(boolean veg);
}
