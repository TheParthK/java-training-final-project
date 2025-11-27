package com.example.OnlineFoodOrderingSystem.service.impl;


import com.example.OnlineFoodOrderingSystem.entity.OrderAddress;
import com.example.OnlineFoodOrderingSystem.exception.ResourceNotFoundException;
import com.example.OnlineFoodOrderingSystem.repository.OrderAddressRepository;
import com.example.OnlineFoodOrderingSystem.service.OrderAddressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderAddressServiceImpl implements OrderAddressService {

    private final OrderAddressRepository orderAddressRepository;

    public OrderAddressServiceImpl(OrderAddressRepository orderAddressRepository) {
        this.orderAddressRepository = orderAddressRepository;
    }

    @Override
    public OrderAddress save(OrderAddress address) {
        return orderAddressRepository.save(address);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderAddress getByOrderId(Long orderId) {
        OrderAddress addr = orderAddressRepository.findByOrderId(orderId);
        if (addr == null) {
            throw new ResourceNotFoundException("OrderAddress", "orderId", orderId);
        }
        return addr;
    }

    @Override
    public OrderAddress update(Long id, OrderAddress address) {
        OrderAddress existing = orderAddressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrderAddress", "id", id));
        existing.setContactName(address.getContactName());
        existing.setContactPhone(address.getContactPhone());
        existing.setAddressLine1(address.getAddressLine1());
        existing.setAddressLine2(address.getAddressLine2());
        existing.setCity(address.getCity());
        existing.setState(address.getState());
        existing.setPostalCode(address.getPostalCode());
        existing.setCountry(address.getCountry());
        existing.setLatitude(address.getLatitude());
        existing.setLongitude(address.getLongitude());
        existing.setAddressType(address.getAddressType());
        return orderAddressRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!orderAddressRepository.existsById(id)) {
            throw new ResourceNotFoundException("OrderAddress", "id", id);
        }
        orderAddressRepository.deleteById(id);
    }
}
