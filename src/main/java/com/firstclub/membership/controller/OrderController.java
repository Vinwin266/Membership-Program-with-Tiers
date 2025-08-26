package com.firstclub.membership.controller;

import com.firstclub.membership.model.OrderRecord;
import com.firstclub.membership.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @PostMapping
    public ResponseEntity<OrderRecord> createOrder(@RequestBody Map<String, String> body) {
        Long userId = Long.valueOf(body.get("userId"));
        LocalDate date = LocalDate.parse(body.getOrDefault("date", LocalDate.now().toString()));
        double total = Double.parseDouble(body.get("totalValue"));
        OrderRecord o = orderService.createOrder(userId, date, total);
        return ResponseEntity.ok(o);
    }
}
