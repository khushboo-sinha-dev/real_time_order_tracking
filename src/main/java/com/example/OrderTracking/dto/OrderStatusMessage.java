package com.example.OrderTracking.dto;

import com.example.OrderTracking.ordertracking.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderStatusMessage {
    private String orderNumber;
    private OrderStatus status;

}
