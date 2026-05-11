package com.example.shp.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

//khoa khám
@Entity
@Table(name = "departments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "department")
    private List<Appointment> appointments;

    @Column(name = "is_active")
    private Boolean isActive;

}