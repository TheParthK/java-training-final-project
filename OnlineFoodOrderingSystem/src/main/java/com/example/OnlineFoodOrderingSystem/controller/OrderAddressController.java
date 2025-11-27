package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.entity.OrderAddress;
import com.example.OnlineFoodOrderingSystem.service.OrderAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order-addresses")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderAddressController {

    @Autowired
    private OrderAddressService orderAddressService;

    @PostMapping
    public ResponseEntity<OrderAddress> createAddress(@RequestBody OrderAddress address) {
        return ResponseEntity.ok(orderAddressService.save(address));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<OrderAddress> getByOrderId(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderAddressService.getByOrderId(orderId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderAddress> updateAddress(@PathVariable Long id, @RequestBody OrderAddress address) {
        return ResponseEntity.ok(orderAddressService.update(id, address));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long id) {
        orderAddressService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
