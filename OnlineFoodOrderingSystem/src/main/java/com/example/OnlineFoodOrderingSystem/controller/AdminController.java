package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.entity.*;
import com.example.OnlineFoodOrderingSystem.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // -------- Users --------
    @GetMapping("/users")
    public List<User> getUsers() { return adminService.getAllUsers(); }

    @PutMapping("/users/{id}")
    public User updateUser(@RequestBody User u) { return adminService.updateUser(u); }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) { adminService.deleteUser(id); }

    // -------- Restaurants --------
    @GetMapping("/restaurants")
    public List<Restaurant> getRestaurants() { return adminService.getAllRestaurants(); }

    @PutMapping("/restaurants/{id}")
    public Restaurant updateRestaurant(@RequestBody Restaurant r) { return adminService.updateRestaurant(r); }

    @DeleteMapping("/restaurants/{id}")
    public void deleteRestaurant(@PathVariable Long id) { adminService.deleteRestaurant(id); }

    // -------- Menu Items --------
    @GetMapping("/menu-items")
    public List<MenuItem> getMenuItems() { return adminService.getAllMenuItems(); }

    @PutMapping("/menu-items/{id}")
    public MenuItem updateMenuItem(@RequestBody MenuItem m) { return adminService.updateMenuItem(m); }

    @DeleteMapping("/menu-items/{id}")
    public void deleteMenuItem(@PathVariable Long id) { adminService.deleteMenuItem(id); }

    // -------- Orders --------
    @GetMapping("/orders")
    public List<Order> getOrders() { return adminService.getAllOrders(); }

    @PutMapping("/orders/{id}")
    public Order updateOrder(@RequestBody Order o) { return adminService.updateOrder(o); }

    @DeleteMapping("/orders/{id}")
    public void deleteOrder(@PathVariable Long id) { adminService.deleteOrder(id); }

    // -------- Order Items --------
    @GetMapping("/order-items")
    public List<OrderItem> getOrderItems() { return adminService.getAllOrderItems(); }

    @PutMapping("/order-items/{id}")
    public OrderItem updateOrderItem(@RequestBody OrderItem oi) { return adminService.updateOrderItem(oi); }

    @DeleteMapping("/order-items/{id}")
    public void deleteOrderItem(@PathVariable Long id) { adminService.deleteOrderItem(id); }

    // -------- Cart Items --------
    @GetMapping("/cart-items")
    public List<CartItem> getCartItems() { return adminService.getAllCartItems(); }

    @PutMapping("/cart-items/{id}")
    public CartItem updateCartItem(@RequestBody CartItem c) { return adminService.updateCartItem(c); }

    @DeleteMapping("/cart-items/{id}")
    public void deleteCartItem(@PathVariable Long id) { adminService.deleteCartItem(id); }

}
