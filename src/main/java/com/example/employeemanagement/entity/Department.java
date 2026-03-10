package com.example.employeemanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "departments")
@Data           // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Default constructor (required by JPA)
@AllArgsConstructor // All-args constructor (convenience)
@Builder         // Builder pattern (modern instantiation)
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String departmentName;
}
