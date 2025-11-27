package com.example.OnlineFoodOrderingSystem.service;

import com.example.OnlineFoodOrderingSystem.entity.Order;
import java.util.List;

public interface OrderService {
    Order create(Order order);
    Order getById(Long id);
    List<Order> getAll();
    List<Order> getByCustomerId(Long customerId);
    Order updateStatus(Long id, String status);
    void delete(Long id);
    Order assignDeliveryAgent(Long orderId, Long agentId);

}
