package com.example.OnlineFoodOrderingSystem.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
public class RestaurantDto {

    private Long id;

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotBlank
    @Size(max = 300)
    private String address;

    @Size(max = 100)
    private String cuisine;

    /**
     * URL or path to image. Keep optional for now.
     */
    @Size(max = 500)
    private String imageUrl;
}
