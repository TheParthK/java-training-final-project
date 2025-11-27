package com.example.OnlineFoodOrderingSystem.repository;


import com.example.OnlineFoodOrderingSystem.entity.OrderAddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderAddressRepository extends JpaRepository<OrderAddress, Long> {

    // Find address by order id
    OrderAddress findByOrderId(Long orderId);
}
