package com.example.OnlineFoodOrderingSystem.service.impl;


import com.example.OnlineFoodOrderingSystem.entity.Restaurant;
import com.example.OnlineFoodOrderingSystem.exception.ResourceNotFoundException;
import com.example.OnlineFoodOrderingSystem.repository.RestaurantRepository;
import com.example.OnlineFoodOrderingSystem.service.RestaurantService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    public Restaurant create(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant update(Long id, Restaurant restaurant) {
        Restaurant existing = getById(id);
        existing.setName(restaurant.getName());
        existing.setAddress(restaurant.getAddress());
        existing.setCuisine(restaurant.getCuisine());
        existing.setImageUrl(restaurant.getImageUrl());
        return restaurantRepository.save(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public Restaurant getById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Restaurant> getAll() {
        return restaurantRepository.findAll();
    }

    @Override
    public void delete(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Restaurant", "id", id);
        }
        restaurantRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Restaurant> findByCuisine(String cuisine) {
        return restaurantRepository.findByCuisineContainingIgnoreCase(cuisine);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Restaurant> searchByName(String name) {
        return restaurantRepository.findByNameContainingIgnoreCase(name);
    }
}
