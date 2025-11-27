package com.example.OnlineFoodOrderingSystem.service;

import com.example.OnlineFoodOrderingSystem.entity.CartItem;
import com.example.OnlineFoodOrderingSystem.entity.User;
import com.example.OnlineFoodOrderingSystem.repository.CartItemRepository;
import com.example.OnlineFoodOrderingSystem.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartItemRepo;
    private final UserRepository userRepository;

    public CartService(CartItemRepository cartItemRepo, UserRepository userRepository) {
        this.cartItemRepo = cartItemRepo;
        this.userRepository = userRepository;
    }


    public User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    public CartItem addItem(User user, CartItem item) {
        CartItem existing = cartItemRepo.findByUser(user).stream()
                .filter(i -> i.getMenuItemId().equals(item.getMenuItemId()))
                .findFirst()
                .orElse(null);
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
            return cartItemRepo.save(existing);
        } else {
            item.setUser(user);
            return cartItemRepo.save(item);
        }
    }

    public List<CartItem> getCart(User user) {
        return cartItemRepo.findByUser(user);
    }

    @Transactional
    public void removeItem(User user, Long menuItemId) {
        cartItemRepo.deleteByUserAndMenuItemId(user, menuItemId);
    }

    @Transactional
    public void clearCart(User user) {
        cartItemRepo.deleteAll(cartItemRepo.findByUser(user));
    }

    @Transactional
    public CartItem updateItemQuantity(User user, Long menuItemId, int quantity) {
        CartItem existing = cartItemRepo.findByUser(user).stream()
                .filter(i -> i.getMenuItemId().equals(menuItemId))
                .findFirst()
                .orElse(null);
        if (existing != null) {
            existing.setQuantity(quantity);
            return cartItemRepo.save(existing);
        }
        return null;
    }
}
