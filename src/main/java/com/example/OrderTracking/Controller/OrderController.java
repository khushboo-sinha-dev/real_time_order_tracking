package com.example.OrderTracking.Controller;

import com.example.OrderTracking.Service.OrderService;
import com.example.OrderTracking.entity.Order;
import com.example.OrderTracking.ordertracking.enums.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    // ✅1 create order
    @PostMapping
    public ResponseEntity<Order> createOrder(){
        Order order = orderService.createOrder();
        return ResponseEntity.ok(order);
    }
    //✅ BROWSER FRIENDLY: CREATE ORDER USING GET
    @GetMapping("/create")
    public Order createOrderFromBrowser() {
        return orderService.createOrder();
    }
    //✅2 get order by order number
    @GetMapping("/{orderNumber}")
    public ResponseEntity<Order> getOrder(@PathVariable String orderNumber){
        Order order = orderService.getOrderByOrderNumber(orderNumber);
        return ResponseEntity.ok(order);
    }
    // ✅ HEALTH CHECK
    @GetMapping
    public String test() {
        return "Order Tracking API is running 🚀";
    }
    @PutMapping("/{orderNumber}/status")
    public Order updateStatus(
            @PathVariable String orderNumber,
            @RequestParam OrderStatus status
    ) {
        return orderService.updateStatus(orderNumber, status);
    }
    @GetMapping("/{orderNumber}/status/update")
    public Order updateStatusFromBrowser(
            @PathVariable String orderNumber,
            @RequestParam OrderStatus status
    ) {
        return orderService.updateStatus(orderNumber, status);
    }



}
