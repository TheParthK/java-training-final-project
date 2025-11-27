package com.example.OnlineFoodOrderingSystem.entity.enums;


/**
 * Order lifecycle statuses used across the application.
 */
public enum OrderStatus {
    ORDER_PLACED,
    PREPARING,
    CONFIRMED,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED
}
