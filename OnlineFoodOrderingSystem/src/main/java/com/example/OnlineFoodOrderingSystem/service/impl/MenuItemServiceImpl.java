package com.example.OnlineFoodOrderingSystem.service.impl;


import com.example.OnlineFoodOrderingSystem.entity.MenuItem;
import com.example.OnlineFoodOrderingSystem.entity.Restaurant;
import com.example.OnlineFoodOrderingSystem.exception.ResourceNotFoundException;
import com.example.OnlineFoodOrderingSystem.repository.MenuItemRepository;
import com.example.OnlineFoodOrderingSystem.repository.RestaurantRepository;
import com.example.OnlineFoodOrderingSystem.service.MenuItemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    public MenuItemServiceImpl(MenuItemRepository menuItemRepository,
                               RestaurantRepository restaurantRepository) {
        this.menuItemRepository = menuItemRepository;
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    public MenuItem create(MenuItem menuItem) {
        // ensure restaurant exists if menuItem carries restaurant object
        if (menuItem.getRestaurant() != null && menuItem.getRestaurant().getId() != null) {
            Restaurant r = restaurantRepository.findById(menuItem.getRestaurant().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", menuItem.getRestaurant().getId()));
            menuItem.setRestaurant(r);
        }
        return menuItemRepository.save(menuItem);
    }

    @Override
    public MenuItem createForRestaurant(Long restaurantId, MenuItem menuItem) {
        Restaurant r = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", restaurantId));
        menuItem.setRestaurant(r);
        return menuItemRepository.save(menuItem);
    }

    @Override
    public MenuItem update(Long id, MenuItem menuItem) {
        MenuItem existing = getById(id);
        existing.setName(menuItem.getName());
        existing.setPrice(menuItem.getPrice());
        existing.setVeg(menuItem.isVeg());
        // update restaurant relation only if provided
        if (menuItem.getRestaurant() != null && menuItem.getRestaurant().getId() != null) {
            Restaurant r = restaurantRepository.findById(menuItem.getRestaurant().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", menuItem.getRestaurant().getId()));
            existing.setRestaurant(r);
        }
        return menuItemRepository.save(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public MenuItem getById(Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MenuItem> getByRestaurantId(Long restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MenuItem> searchByName(String name) {
        return menuItemRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MenuItem> findByVeg(boolean veg) {
        return menuItemRepository.findByVeg(veg);
    }

    @Override
    public void delete(Long id) {
        if (!menuItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("MenuItem", "id", id);
        }
        menuItemRepository.deleteById(id);
    }
}
