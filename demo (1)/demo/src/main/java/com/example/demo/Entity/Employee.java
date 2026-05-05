package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
// @Table(name="employees")
public class Employee {
    @Id
    private int id;
    // @Column(name="first_name")
    private String firstName;
    // @Column(name="last_name")
    private String lastName;
    // @Column(name="email_students",nullable = false,unique = true)
    private String email;


    
}
