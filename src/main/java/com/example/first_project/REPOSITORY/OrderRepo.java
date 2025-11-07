package com.example.first_project.REPOSITORY;

import com.example.first_project.MODEL.Order;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface OrderRepo extends ReactiveCrudRepository<Order,Long> {
    Flux<Order>findByUserId(Long userId);
}
