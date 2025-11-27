package com.example.OnlineFoodOrderingSystem.service.impl;

import com.example.OnlineFoodOrderingSystem.entity.DeliveryAgent;
import com.example.OnlineFoodOrderingSystem.exception.ResourceNotFoundException;
import com.example.OnlineFoodOrderingSystem.repository.DeliveryAgentRepository;
import com.example.OnlineFoodOrderingSystem.service.DeliveryAgentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DeliveryAgentServiceImpl implements DeliveryAgentService {

    private final DeliveryAgentRepository repository;

    public DeliveryAgentServiceImpl(DeliveryAgentRepository repository) {
        this.repository = repository;
    }

    @Override
    public DeliveryAgent create(DeliveryAgent agent) {
        return repository.save(agent);
    }

    @Override
    @Transactional(readOnly = true)
    public DeliveryAgent getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DeliveryAgent", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryAgent> getAll() {
        return repository.findAll();
    }

    @Override
    public DeliveryAgent update(DeliveryAgent agent) {
        DeliveryAgent existing = getById(agent.getId());
        existing.setName(agent.getName());
        existing.setPhone(agent.getPhone());
        existing.setAvailable(agent.getAvailable());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        DeliveryAgent existing = getById(id);
        repository.delete(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryAgent> getAvailableAgents() {
        return repository.findByAvailableTrue();
    }
}
