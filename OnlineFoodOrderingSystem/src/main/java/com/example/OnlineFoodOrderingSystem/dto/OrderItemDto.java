package com.example.OnlineFoodOrderingSystem.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
@Data
public class OrderItemDto {
    @NotNull
    private Long menuItemId;

    @NotNull
    private Integer quantity;

    @NotNull
    private Double price;
}
