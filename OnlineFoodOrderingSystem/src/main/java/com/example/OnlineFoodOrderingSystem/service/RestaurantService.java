package com.example.OnlineFoodOrderingSystem.service;


import com.example.OnlineFoodOrderingSystem.entity.Restaurant;

import java.util.List;

public interface RestaurantService {
    Restaurant create(Restaurant restaurant);
    Restaurant update(Long id, Restaurant restaurant);
    Restaurant getById(Long id);
    List<Restaurant> getAll();
    void delete(Long id);
    List<Restaurant> findByCuisine(String cuisine);
    List<Restaurant> searchByName(String name);
}
