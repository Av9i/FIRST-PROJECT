package com.example.first_project.MODEL;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("orders")

public class Order {
    @Id
    private Long id;
    private Long userId;
    private String product;
    private Double amount;
}
