package com.ivan_naumenko.demospring.controller;

import com.ivan_naumenko.demospring.dto.CreateOrderRequest;
import com.ivan_naumenko.demospring.dto.OrderResponse;
import com.ivan_naumenko.demospring.model.Order;
import com.ivan_naumenko.demospring.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/pay")
    public void pay(@RequestParam int amount) {
        orderService.pay(amount);
    }

    @PostMapping("/create")
    public OrderResponse create(@RequestParam CreateOrderRequest request) {
        return orderService.create(request);
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }

}
