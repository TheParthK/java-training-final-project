package com.example.OnlineFoodOrderingSystem.service.impl;

import com.example.OnlineFoodOrderingSystem.entity.Order;
import com.example.OnlineFoodOrderingSystem.exception.ResourceNotFoundException;
import com.example.OnlineFoodOrderingSystem.repository.OrderAddressRepository;
import com.example.OnlineFoodOrderingSystem.repository.OrderRepository;
import com.example.OnlineFoodOrderingSystem.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderAddressRepository addressRepository;

    @Override
    public Order create(Order order) {
        // cascade saves items automatically
        return orderRepository.save(order);
    }

    @Override
    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> getByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    @Override
    public Order updateStatus(Long id, String status) {
        Order order = getById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Override
    public void delete(Long id) {
        Order order = getById(id);
        orderRepository.delete(order);
    }

//    assigning delivery agent
    @Override
    public Order assignDeliveryAgent(Long orderId, Long agentId) {
        Order order = getById(orderId); // reuse your getById method
        order.setDeliveryAgentId(agentId);
//        order.setStatus("OUT_FOR_DELIVERY"); // optional, update status
        return orderRepository.save(order);
    }

}
