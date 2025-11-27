package com.example.OnlineFoodOrderingSystem.service;


import com.example.OnlineFoodOrderingSystem.entity.MenuItem;

import java.util.List;

public interface MenuItemService {
    MenuItem create(MenuItem menuItem);
    MenuItem createForRestaurant(Long restaurantId, MenuItem menuItem);
    MenuItem update(Long id, MenuItem menuItem);
    MenuItem getById(Long id);
    List<MenuItem> getByRestaurantId(Long restaurantId);
    List<MenuItem> searchByName(String name);
    List<MenuItem> findByVeg(boolean veg);
    void delete(Long id);
}
