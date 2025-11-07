package com.example.first_project.SERVICE;

import com.example.first_project.MODEL.Order;
import com.example.first_project.REPOSITORY.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service

public class OrderService {
    @Autowired
    private OrderRepo orderRepo;

    public Mono<Order> createOrder(Order order)
    {
        return orderRepo.save(order);
    }

    public Mono<Order> getOrderById(Long id)
    {
        return orderRepo.findById(id);
    }

    public Flux<Order>  getAllOrders()
    {
        return orderRepo.findAll();
    }

    public Flux<Order> getAllOrdersbyUserId(Long userId)
    {
        return orderRepo.findByUserId(userId);
    }

    public Mono<Order> updateOrder(Long id,Order order)
    {
        return orderRepo.findById(id)
                .flatMap(already->{
                    already.setUserId(order.getUserId());
                    already.setProduct(order.getProduct());
                    already.setAmount(order.getAmount());
                    return orderRepo.save(already);
                });
    }

    public Mono<Void> deleteOrder(Long id)
    {
        return orderRepo.deleteById(id);
    }

}
