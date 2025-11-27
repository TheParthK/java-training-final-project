package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.entity.Order;
import com.example.OnlineFoodOrderingSystem.service.DeliveryAgentOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/delivery/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class DeliveryAgentOrderController {

    private final DeliveryAgentOrderService service;

    public DeliveryAgentOrderController(DeliveryAgentOrderService service) {
        this.service = service;
    }

    /** Get all unassigned orders */
    @GetMapping("/unassigned")
    public ResponseEntity<List<Order>> getUnassignedOrders() {
        return ResponseEntity.ok(service.getUnassignedOrders());
    }

    /** Assign self to an order using query param */
    @PutMapping("/{orderId}/assign")
    public ResponseEntity<Order> assignOrder(@PathVariable Long orderId,
                                             @RequestParam Long agentId) {
        return ResponseEntity.ok(service.assignOrder(orderId, agentId));
    }

    /** Update order tracking/status using query param for agentId */
    @PutMapping("/{orderId}/tracking")
    public ResponseEntity<Order> updateTracking(@PathVariable Long orderId,
                                                @RequestParam Long agentId,
                                                @RequestParam String status) {
        return ResponseEntity.ok(service.updateOrderTracking(orderId, agentId, status));
    }

    @GetMapping("/my-orders/{agentId}")
    public ResponseEntity<List<Order>> getMyOrders(@PathVariable Long agentId) {
        return ResponseEntity.ok(service.getOrdersForAgent(agentId));
    }

}
