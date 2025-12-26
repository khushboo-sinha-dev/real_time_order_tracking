package com.example.OrderTracking.Service;
import com.example.OrderTracking.dto.OrderStatusMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import com.example.OrderTracking.Repository.OrderRepository;
import com.example.OrderTracking.entity.Order;
import com.example.OrderTracking.ordertracking.enums.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final SimpMessagingTemplate simpMessagingTemplate;

    public Order createOrder() {
        Order order = Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .status(OrderStatus.PLACED)
                .createdAt(LocalDateTime.now())
                .build();

        return orderRepository.save(order);
    }
    public Order getOrderByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
    public Order updateStatus(String orderNumber, OrderStatus status) {

        Order order = getOrderByOrderNumber(orderNumber);
        order.setStatus(status);

        Order saved = orderRepository.save(order);

        // 🔥 WebSocket push
        simpMessagingTemplate.convertAndSend(
                "/topic/order-status",
                new OrderStatusMessage(orderNumber, status)
        );

        return saved;
    }

}
