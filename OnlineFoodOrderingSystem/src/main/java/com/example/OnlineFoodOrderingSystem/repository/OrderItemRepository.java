package com.example.OnlineFoodOrderingSystem.repository;


import com.example.OnlineFoodOrderingSystem.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Fetch items by order id
    List<OrderItem> findByOrderId(Long orderId);
}
