package com.ivan_naumenko.demospring.service;

import com.ivan_naumenko.demospring.aspect.LogExecutionTime;
import com.ivan_naumenko.demospring.dto.CreateOrderRequest;
import com.ivan_naumenko.demospring.dto.OrderResponse;
import com.ivan_naumenko.demospring.exception.OrderNotFoundException;
import com.ivan_naumenko.demospring.model.Order;
import lombok.AllArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
@AllArgsConstructor
public class OrderService {
    private final PaymentService paymentService;
    private final AtomicLong id = new AtomicLong(0);

    private final Map<Long, Order> orders =
            new ConcurrentHashMap<>();

    @LogExecutionTime
    public void pay(long amount) {
        paymentService.pay(amount);
    }

    @LogExecutionTime
    public OrderResponse create(CreateOrderRequest request) {

        Order order = new Order();

        order.setId(id.incrementAndGet());
        order.setProductName(request.productName());
        order.setAmount(request.amount());

        pay(request.amount());

        orders.put(order.getId(), order);

        return new OrderResponse(order.getId(), order.getProductName(), order.getAmount());
    }

    @LogExecutionTime
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    @LogExecutionTime
    public OrderResponse getOrderById(Long id) {
        Order order = orders.get(id);

        if (order == null) {
            throw new OrderNotFoundException(
                    "Заказ не найден: " + id
            );
        }

        return new OrderResponse(order.getId(), order.getProductName(), order.getAmount());
    }

    @LogExecutionTime
    public void deleteOrder(Long id) {
        Order order = orders.get(id);

        if (order == null) {
            throw new OrderNotFoundException(
                    "Заказ не найден: " + id
            );
        }

        orders.remove(id);
    }
}
