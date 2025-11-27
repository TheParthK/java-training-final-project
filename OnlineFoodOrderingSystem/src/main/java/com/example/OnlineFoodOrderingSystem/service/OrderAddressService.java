package com.example.OnlineFoodOrderingSystem.service;

import com.example.OnlineFoodOrderingSystem.entity.OrderAddress;

public interface OrderAddressService {
    OrderAddress save(OrderAddress address);
    OrderAddress getByOrderId(Long orderId);
    OrderAddress update(Long id, OrderAddress address);
    void delete(Long id);
}
