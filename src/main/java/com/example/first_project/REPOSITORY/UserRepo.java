package com.example.first_project.REPOSITORY;

import com.example.first_project.MODEL.Order;
import com.example.first_project.MODEL.User;
import com.example.first_project.MODEL.UserOrderCountDto;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface UserRepo extends ReactiveCrudRepository<User,Long>
{
    // query to find users by id
    @Query("SELECT * from users where username = $1")
    Mono<User> findById(long id);

    // sub query to select those users who place at least one order
    @Query("SELECT * FROM users WHERE id IN (SELECT DISTINCT user_id FROM orders)")
    Flux<User> findUsersWithOrders();

    // sub query to select those users who have not placed any order
    @Query("SELECT * FROM users WHERE id NOT IN (SELECT DISTINCT user_id FROM orders)")
    Flux<User> findUsersWithoutOrders();

    // sub query to select those users who have placed order more than a particular amount
    @Query("SELECT * FROM users where id IN (SELECT user_id FROM orders WHERE amount>$1)")
    Flux<User> findUsersWithOrdersAboveAmount(Double amount);

    // innerjoin to fetch the data that matches in both table means return all the user with atkleast on order
    @Query("SELECT u.* FROM users u INNER JOIN orders o ON u.id = o.user_id")
    Flux<User> findUsersWithOrdersInnerJoin();

    // left join to fetch all the users even if user have no order
    @Query("SELECT u.* FROM users u LEFT JOIN orders o ON u.id = o.user_id")
    Flux<User> findUsersWithoutOrdersleftjoin();

    // right join to fetch all the orders even user not exist but we use on delete cascade so no mean to use this
    @Query("SELECT o.* FROM orders o RIGHT JOIN users u ON u.id = o.user_id")
    Flux<Order> findAllOrdersWithUsers();

    // group by query to count the number of orders per users
    @Query("SELECT u.username, COUNT(o.id) AS total_orders " +
            "FROM users u JOIN orders o ON u.id = o.user_id " +
            "GROUP BY u.username")
    Flux<UserOrderCountDto> countOrdersPerUser();


    // conditional group by query to find the users have more than particular number of orders
    @Query("SELECT u.username, COUNT(o.id) AS total_orders " +
            "FROM users u JOIN orders o ON u.id = o.user_id " +
            "GROUP BY u.username HAVING COUNT(o.id) > :minOrders")
    Flux<UserOrderCountDto> countOrdersPerUserGreaterThan(Integer minOrders);


}
