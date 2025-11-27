package com.example.OnlineFoodOrderingSystem.dto;

import lombok.Data;

@Data
public class CartItemDto {
    private Long menuItemId;
    private String name;
    private Double price;
    private Integer quantity;
    private Long userId; // frontend sends this
}
