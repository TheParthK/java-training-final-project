package com.example.OnlineFoodOrderingSystem.dto;

import com.example.OnlineFoodOrderingSystem.entity.enums.OrderStatus;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class OrderDto {
    @NotNull
    private Long customerId;

    @NotNull
    private Long restaurantId;

    @NotNull
    private Double totalAmount;

    private String status; // optional, default ORDER_PLACED

    private List<OrderItemDto> items;

    private OrderAddressDto address;
}
