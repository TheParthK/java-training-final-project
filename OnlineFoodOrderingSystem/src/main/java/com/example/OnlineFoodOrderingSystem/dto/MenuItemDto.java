package com.example.OnlineFoodOrderingSystem.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
public class MenuItemDto {

    private Long id;

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotNull
    private Double price;

    private Boolean isVeg;

    @NotNull
    private Long restaurantId;
}
