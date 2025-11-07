package com.example.first_project.MODEL;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("users")

public class User {
    @Id
    private Long id;
    private String username;
    private String password;
    private String email;
    private String contactnumber;

}
