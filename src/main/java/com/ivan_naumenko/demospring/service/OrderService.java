package com.ivan_naumenko.demospring.service;

import com.ivan_naumenko.demospring.aspect.LogExecutionTime;
import com.ivan_naumenko.demospring.dto.CreateOrderRequest;
import com.ivan_naumenko.demospring.dto.OrderResponse;
import com.ivan_naumenko.demospring.exception.OrderNotFoundException;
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
    private final AtomicLong id = new AtomicLong(0);

    private final Map<Long, Order> orders =
            new ConcurrentHashMap<>();

    @LogExecutionTime
    public OrderResponse create(CreateOrderRequest request) {

        Order order = new Order();

        order.setId(id.incrementAndGet());
        order.setProductName(request.productName());
        order.setAmount(request.amount());

        paymentService.pay(request.amount());

        orders.put(order.getId(), order);

        return new OrderResponse(order.getId(), order.getProductName(), order.getAmount());
    }

    @LogExecutionTime
    public List<OrderResponse> getAllOrders() {
        return orders.values().stream()
                .map(order -> new OrderResponse(
                        order.getId(),
                        order.getProductName(),
                        order.getAmount()
                ))
                .toList();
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
        if (orders.remove(id) == null) {
            throw new OrderNotFoundException(
                    "Заказ не найден: " + id
            );
        }
    }
}
