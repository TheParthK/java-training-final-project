package com.example.OnlineFoodOrderingSystem.service;

import com.example.OnlineFoodOrderingSystem.entity.Order;
import com.example.OnlineFoodOrderingSystem.repository.OrderRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
public class DeliveryAgentOrderService {

    private final OrderRepository orderRepository;

    public DeliveryAgentOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /** Get orders where deliveryAgentId is null */
    public List<Order> getUnassignedOrders() {
        return orderRepository.findByDeliveryAgentIdIsNull();
    }

    /** Assign an agent to an order */
    public Order assignOrder(Long orderId, Long agentId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));

        if (order.getDeliveryAgentId() != null) {
            throw new IllegalStateException("Order already assigned");
        }

        order.setDeliveryAgentId(agentId);
        return orderRepository.save(order);
    }

    /** Update order status/tracking (only allowed for assigned agent) */
    public Order updateOrderTracking(Long orderId, Long agentId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));

        if (!agentId.equals(order.getDeliveryAgentId())) {
            throw new IllegalStateException("You are not assigned to this order");
        }

        order.setStatus(status);
        return orderRepository.save(order);
    }
    /** Get all orders assigned to a particular delivery agent */
    public List<Order> getOrdersForAgent(Long agentId) {
        return orderRepository.findByDeliveryAgentId(agentId);
    }

}
