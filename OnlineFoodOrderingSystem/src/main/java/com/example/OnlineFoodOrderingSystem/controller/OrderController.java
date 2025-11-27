package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.dto.OrderDto;
import com.example.OnlineFoodOrderingSystem.entity.Order;
import com.example.OnlineFoodOrderingSystem.entity.OrderAddress;
import com.example.OnlineFoodOrderingSystem.entity.OrderItem;
import com.example.OnlineFoodOrderingSystem.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderDto dto) {
        Order order = Order.builder()
                .customerId(dto.getCustomerId())
                .restaurantId(dto.getRestaurantId())
                .totalAmount(BigDecimal.valueOf(dto.getTotalAmount()))
                .status(dto.getStatus() != null ? dto.getStatus() : "ORDER_PLACED")
                .build();

        // add items
        if (dto.getItems() != null) {
            dto.getItems().forEach(itemDto -> {
                order.addItem(OrderItem.builder()
                        .menuItemId(itemDto.getMenuItemId())
                        .quantity(itemDto.getQuantity())
                        .price(BigDecimal.valueOf(itemDto.getPrice()))
                        .build());
            });
        }

        // add address
        if (dto.getAddress() != null) {
            OrderAddress address = OrderAddress.builder()
                    .contactName(dto.getAddress().getContactName())
                    .contactPhone(dto.getAddress().getContactPhone())
                    .addressLine1(dto.getAddress().getAddressLine1())
                    .addressLine2(dto.getAddress().getAddressLine2())
                    .city(dto.getAddress().getCity())
                    .state(dto.getAddress().getState())
                    .postalCode(dto.getAddress().getPostalCode())
                    .country(dto.getAddress().getCountry())
                    .order(order) // link
                    .build();
            order.setItems(order.getItems()); // already added above
        }

        return ResponseEntity.ok(orderService.create(order));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getById(id));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Order>> getByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(orderService.getByCustomerId(customerId));
    }


//    assigning order to delivery person
@PutMapping("/{orderId}/assign-agent")
public ResponseEntity<Order> assignDeliveryAgent(
        @PathVariable Long orderId,
        @RequestParam Long agentId) {
    return ResponseEntity.ok(orderService.assignDeliveryAgent(orderId, agentId));
}

}
