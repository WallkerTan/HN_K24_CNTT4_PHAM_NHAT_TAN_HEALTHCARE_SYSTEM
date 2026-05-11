package com.example.shp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "doctors")
@Data
@NoArgsConstructor
@AllArgsConstructor
@PrimaryKeyJoinColumn(name = "person_id")
public class Doctor extends Person {
    private String education;
    private String experience;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}