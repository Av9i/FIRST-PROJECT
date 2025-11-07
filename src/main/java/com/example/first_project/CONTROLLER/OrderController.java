package com.example.first_project.CONTROLLER;

import com.example.first_project.MODEL.Order;
import com.example.first_project.SERVICE.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")

public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public Mono<Order> createOrder(@RequestBody Order order)
    {
        return orderService.createOrder(order);
    }

    @GetMapping("/id/{id}")
    public Mono<Order> getOrderById(@PathVariable Long id)
    {
        return orderService.getOrderById(id);
    }

    @GetMapping("/all")
    public Flux<Order> getAllOrders()
    {
        return orderService.getAllOrders();
    }

    @GetMapping("/userId/{userId}")
    public Flux<Order> getOrdersByUserId(@PathVariable Long userId)
    {
        return orderService.getAllOrdersbyUserId(userId);
    }

    @PutMapping("/update/{id}")
    public Mono<Order> updateOrderById(@PathVariable Long id, @RequestBody Order order)
    {
        return orderService.updateOrder(id, order);
    }

    @DeleteMapping("/delete/{id}")
    public Mono<Void> deleteorderById(@PathVariable Long id)
    {
        return orderService.deleteOrder(id);
    }

}
