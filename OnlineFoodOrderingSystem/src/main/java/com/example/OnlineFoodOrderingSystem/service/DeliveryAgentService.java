package com.example.OnlineFoodOrderingSystem.service;

import com.example.OnlineFoodOrderingSystem.entity.DeliveryAgent;
import java.util.List;

public interface DeliveryAgentService {
    DeliveryAgent create(DeliveryAgent agent);
    DeliveryAgent getById(Long id);
    List<DeliveryAgent> getAll();
    DeliveryAgent update(DeliveryAgent agent);
    void delete(Long id);
    List<DeliveryAgent> getAvailableAgents();
}
