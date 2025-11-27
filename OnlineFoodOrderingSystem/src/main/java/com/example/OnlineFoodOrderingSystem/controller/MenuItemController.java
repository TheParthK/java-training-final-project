package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.dto.MenuItemDto;
import com.example.OnlineFoodOrderingSystem.entity.MenuItem;
import com.example.OnlineFoodOrderingSystem.exception.ResourceNotFoundException;
import com.example.OnlineFoodOrderingSystem.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class MenuItemController {

    private final MenuItemService menuItemService;

    // Get all menu items for a restaurant
    @GetMapping("/restaurants/{restaurantId}/items")
    public List<MenuItemDto> getItemsByRestaurant(@PathVariable Long restaurantId) {
        List<MenuItem> items = menuItemService.getByRestaurantId(restaurantId);
        return items.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    // Get menu item by id
    @GetMapping("/items/{id}")
    public MenuItemDto getMenuItemById(@PathVariable Long id) {
        MenuItem item = menuItemService.getById(id);
        if (item == null) {
            throw new ResourceNotFoundException("MenuItem", "id", id);
        }
        return convertToDto(item);
    }

    // Create menu item for a restaurant
    @PostMapping("/restaurants/{restaurantId}/items")
    public MenuItemDto createMenuItem(@PathVariable Long restaurantId,
                                      @Valid @RequestBody MenuItemDto menuItemDto) {
        MenuItem menuItem = convertToEntity(menuItemDto);
        MenuItem created = menuItemService.createForRestaurant(restaurantId, menuItem);
        return convertToDto(created);
    }

    // Update menu item
    @PutMapping("/items/{id}")
    public MenuItemDto updateMenuItem(@PathVariable Long id,
                                      @Valid @RequestBody MenuItemDto menuItemDto) {
        MenuItem menuItem = convertToEntity(menuItemDto);
        MenuItem updated = menuItemService.update(id, menuItem);
        return convertToDto(updated);
    }

    // Delete menu item
    @DeleteMapping("/items/{id}")
    public void deleteMenuItem(@PathVariable Long id) {
        menuItemService.delete(id);
    }

    // Search menu items by name
    @GetMapping("/items/search")
    public List<MenuItemDto> searchByName(@RequestParam String name) {
        List<MenuItem> items = menuItemService.searchByName(name);
        return items.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    // Filter menu items by veg/non-veg
    @GetMapping("/items/filter")
    public List<MenuItemDto> filterByVeg(@RequestParam boolean veg) {
        List<MenuItem> items = menuItemService.findByVeg(veg);
        return items.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    // ----------------------
    // Helper methods
    // ----------------------
    private MenuItemDto convertToDto(MenuItem item) {
        MenuItemDto dto = new MenuItemDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setPrice(item.getPrice().doubleValue());
        dto.setIsVeg(item.isVeg());
        dto.setRestaurantId(item.getRestaurant().getId());
        return dto;
    }

    private MenuItem convertToEntity(MenuItemDto dto) {
        MenuItem item = new MenuItem();
        item.setName(dto.getName());
        item.setPrice(dto.getPrice() != null ? new java.math.BigDecimal(dto.getPrice()) : null);
        item.setVeg(dto.getIsVeg() != null && dto.getIsVeg());
        return item;
    }
}
