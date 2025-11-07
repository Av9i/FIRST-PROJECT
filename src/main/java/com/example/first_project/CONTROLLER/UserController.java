package com.example.first_project.CONTROLLER;

import com.example.first_project.MODEL.Order;
import com.example.first_project.MODEL.User;
import com.example.first_project.MODEL.UserOrderCountDto;
import com.example.first_project.SERVICE.UserService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Crud
    @GetMapping("/id/{id}")
    public Mono<User> findById(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @GetMapping("/all")
    public Flux<User> findAll() {
        return userService.getAllUsers();
    }

    @PostMapping("/create")
    public Mono<User> createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PutMapping("/update/{id}")
    public Mono<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/delete/{id}")
    public Mono<Void> deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    // Advanced Queries
    @GetMapping("/with-orders")
    public Flux<User> getUsersWithOrders() {
        return userService.findUsersWithOrders();
    }

    @GetMapping("/without-orders")
    public Flux<User> getUsersWithoutOrders() {
        return userService.findUsersWithoutOrders();
    }

    @GetMapping("/with-orders-above/{amount}")
    public Flux<User> getUsersWithOrdersAboveAmount(@PathVariable Double amount) {
        return userService.findUsersWithOrdersAboveAmount(amount);
    }

    @GetMapping("/inner-join")
    public Flux<User> getUsersWithOrdersInnerJoin() {
        return userService.findUsersWithOrdersInnerJoin();
    }

    @GetMapping("/left-join")
    public Flux<User> getUsersWithoutOrdersLeftJoin() {
        return userService.findUsersWithoutOrdersLeftJoin();
    }

    @GetMapping("/right-join")
    public Flux<Order> getAllOrdersWithUsers() {
        return userService.findAllOrdersWithUsers();
    }

    @GetMapping("/ordercounts")
    public Flux<UserOrderCountDto> getOrderCounts() {
        return userService.countOrdersPerUser();
    }

    @GetMapping("/ordercounts/{minOrders}")
    public Flux<UserOrderCountDto> getOrderCountsGreaterThan(@PathVariable Integer minOrders) {
        return userService.countOrdersPerUserGreaterThan(minOrders);
    }

}