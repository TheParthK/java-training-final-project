package com.example.OnlineFoodOrderingSystem.service;

import com.example.OnlineFoodOrderingSystem.entity.*;
import com.example.OnlineFoodOrderingSystem.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdminService {

    private final UserRepository userRepo;
//    private final RoleRepository roleRepo;
    private final RestaurantRepository restaurantRepo;
    private final MenuItemRepository menuItemRepo;
    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;
    private final CartItemRepository cartItemRepo;

    public AdminService(UserRepository userRepo,
                        RestaurantRepository restaurantRepo, MenuItemRepository menuItemRepo,
                        OrderRepository orderRepo, OrderItemRepository orderItemRepo,
                        CartItemRepository cartItemRepo) {
        this.userRepo = userRepo;

        this.restaurantRepo = restaurantRepo;
        this.menuItemRepo = menuItemRepo;
        this.orderRepo = orderRepo;
        this.orderItemRepo = orderItemRepo;
        this.cartItemRepo = cartItemRepo;
    }

    // -------- Users --------

    public List<User> getAllUsers() {
        // Simply fetch all users; roles are eagerly loaded via @ElementCollection
        return userRepo.findAll();
    }


    public User updateUser(User user) { return userRepo.save(user); }
    public void deleteUser(Long id) { userRepo.deleteById(id); }

    // -------- Restaurants --------
    public List<Restaurant> getAllRestaurants() { return restaurantRepo.findAll(); }
    public Restaurant updateRestaurant(Restaurant r) { return restaurantRepo.save(r); }
    public void deleteRestaurant(Long id) { restaurantRepo.deleteById(id); }

    // -------- Menu Items --------
    public List<MenuItem> getAllMenuItems() { return menuItemRepo.findAll(); }
    public MenuItem updateMenuItem(MenuItem m) { return menuItemRepo.save(m); }
    public void deleteMenuItem(Long id) { menuItemRepo.deleteById(id); }

    // -------- Orders --------
    public List<Order> getAllOrders() { return orderRepo.findAll(); }
    public Order updateOrder(Order o) { return orderRepo.save(o); }
    public void deleteOrder(Long id) { orderRepo.deleteById(id); }

    // -------- Order Items --------
    public List<OrderItem> getAllOrderItems() { return orderItemRepo.findAll(); }
    public OrderItem updateOrderItem(OrderItem oi) { return orderItemRepo.save(oi); }
//    public  OrderItem patchOrderItem(Object update)
    public void deleteOrderItem(Long id) { orderItemRepo.deleteById(id); }

    // -------- Cart Items --------
    public List<CartItem> getAllCartItems() { return cartItemRepo.findAll(); }
    public CartItem updateCartItem(CartItem c) { return cartItemRepo.save(c); }
    public void deleteCartItem(Long id) { cartItemRepo.deleteById(id); }
}
