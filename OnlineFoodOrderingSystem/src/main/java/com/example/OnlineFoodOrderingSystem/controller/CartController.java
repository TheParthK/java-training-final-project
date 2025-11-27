package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.dto.CartItemDto;
import com.example.OnlineFoodOrderingSystem.entity.CartItem;
import com.example.OnlineFoodOrderingSystem.entity.User;
import com.example.OnlineFoodOrderingSystem.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:4200")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<CartItem> addItem(@RequestBody CartItemDto dto) {
        User user = cartService.findUserById(dto.getUserId());

        CartItem item = new CartItem();
        item.setMenuItemId(dto.getMenuItemId());
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setQuantity(dto.getQuantity());
        item.setUser(user);

        CartItem saved = cartService.addItem(user, item);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(@RequestParam Long userId) {
        User user = cartService.findUserById(userId);
        List<CartItem> items = cartService.getCart(user);
        return ResponseEntity.ok(items);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<List<CartItem>> removeItem(@RequestParam Long menuItemId,
                                                     @RequestParam Long userId) {
        User user = cartService.findUserById(userId);
        cartService.removeItem(user, menuItemId);
        List<CartItem> updated = cartService.getCart(user);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/clear")
    public ResponseEntity<List<CartItem>> clearCart(@RequestParam Long userId) {
        User user = cartService.findUserById(userId);
        cartService.clearCart(user);
        return ResponseEntity.ok(cartService.getCart(user));
    }

    @PutMapping("/update")
    public ResponseEntity<CartItem> updateItem(@RequestBody CartItemDto dto) {
        User user = cartService.findUserById(dto.getUserId());
        CartItem updated = cartService.updateItemQuantity(user, dto.getMenuItemId(), dto.getQuantity());
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
