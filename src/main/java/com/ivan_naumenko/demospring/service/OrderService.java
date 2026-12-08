package com.ivan_naumenko.demospring.service;

import com.ivan_naumenko.demospring.aspect.LogExecutionTime;
import com.ivan_naumenko.demospring.dto.CreateOrderRequest;
import com.ivan_naumenko.demospring.dto.OrderResponse;
import com.ivan_naumenko.demospring.model.Order;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
@AllArgsConstructor
public class OrderService {
    private final PaymentService paymentService;
    static AtomicLong id = new AtomicLong(0);
    static Map<Long, Order> orders = new ConcurrentHashMap<>();

    @LogExecutionTime
    public void pay(int amount) {
        paymentService.pay(amount);
    }

    @LogExecutionTime
    public OrderResponse create(CreateOrderRequest request) {

        Order order = new Order();

        order.setId(id.get());
        order.setProductName(request.productName());
        order.setAmount(request.amount());

        orders.put(order.getId(), order);

        id.incrementAndGet();

        return new OrderResponse(order.getProductName());
    }

    @LogExecutionTime
    public Order getOrderById(Long id) {
        return orders.get(id);
    }

    @LogExecutionTime
    public void deleteOrder(Long id) {
        orders.remove(id);
    }
}
