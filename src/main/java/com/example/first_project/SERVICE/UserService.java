package com.example.first_project.SERVICE;

import com.example.first_project.MODEL.Order;
import com.example.first_project.MODEL.User;
import com.example.first_project.MODEL.UserOrderCountDto;
import com.example.first_project.REPOSITORY.UserRepo;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    // crud operations
    public Mono<User> createUser(User user) {
        return userRepo.save(user);
    }

    public Mono<User> getUser(Long id) {
        return userRepo.findById(id);
    }

    public Flux<User> getAllUsers() {
        return userRepo.findAll();
    }

    public Mono<User> updateUser(Long id, User user) {
        return userRepo.findById(id)
                .flatMap(already -> {
                    already.setUsername(user.getUsername());
                    already.setPassword(user.getPassword());
                    already.setEmail(user.getEmail());
                    already.setContactnumber(user.getContactnumber());
                    return userRepo.save(already);
                });
    }

    public Mono<Void> deleteUser(Long id) {
        return userRepo.deleteById(id);
    }

    //advance Queries
    public Flux<User> findUsersWithOrders() {
        return userRepo.findUsersWithOrders();
    }

    public Flux<User> findUsersWithoutOrders() {
        return userRepo.findUsersWithoutOrders();
    }

    public Flux<User> findUsersWithOrdersAboveAmount(Double amount) {
        return userRepo.findUsersWithOrdersAboveAmount(amount);
    }

    public Flux<User> findUsersWithOrdersInnerJoin() {
        return userRepo.findUsersWithOrdersInnerJoin();
    }

    public Flux<User> findUsersWithoutOrdersLeftJoin() {
        return userRepo.findUsersWithoutOrdersleftjoin();
    }

    public Flux<Order> findAllOrdersWithUsers() {
        return userRepo.findAllOrdersWithUsers();
    }

    public Flux<UserOrderCountDto> countOrdersPerUser() {
        return userRepo.countOrdersPerUser();
    }

    public Flux<UserOrderCountDto> countOrdersPerUserGreaterThan(Integer minOrders) {
        return userRepo.countOrdersPerUserGreaterThan(minOrders);
    }


}