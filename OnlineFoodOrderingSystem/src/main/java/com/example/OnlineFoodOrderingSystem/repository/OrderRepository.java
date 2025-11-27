package com.example.OnlineFoodOrderingSystem.repository;



import com.example.OnlineFoodOrderingSystem.entity.Order;
import com.example.OnlineFoodOrderingSystem.entity.User;
import com.example.OnlineFoodOrderingSystem.entity.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface OrderRepository extends JpaRepository<Order, Long> {

    // Orders placed by a customer (customerId is Long FK in Order)
    List<Order> findByCustomerId(Long customerId);

    // Orders by status (admin views / filters)
    List<Order> findByStatus(OrderStatus status);

    // Orders assigned to a delivery agent
    List<Order> findByDeliveryAgentId(Long deliveryAgentId);

    // Orders for a restaurant
    List<Order> findByRestaurantId(Long restaurantId);
    List<Order> findByDeliveryAgentIdIsNull();

}
