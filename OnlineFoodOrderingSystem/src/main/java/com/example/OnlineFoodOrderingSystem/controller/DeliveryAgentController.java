package com.example.OnlineFoodOrderingSystem.controller;

import com.example.OnlineFoodOrderingSystem.entity.DeliveryAgent;
import com.example.OnlineFoodOrderingSystem.service.DeliveryAgentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/delivery-agents")
@CrossOrigin(origins = "http://localhost:4200")
public class DeliveryAgentController {

    private final DeliveryAgentService service;

    public DeliveryAgentController(DeliveryAgentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DeliveryAgent> create(@RequestBody DeliveryAgent agent) {
        return ResponseEntity.ok(service.create(agent));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryAgent> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<DeliveryAgent>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeliveryAgent> update(@PathVariable Long id, @RequestBody DeliveryAgent agent) {
        agent.setId(id);
        return ResponseEntity.ok(service.update(agent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<DeliveryAgent>> getAvailable() {
        return ResponseEntity.ok(service.getAvailableAgents());
    }
}
