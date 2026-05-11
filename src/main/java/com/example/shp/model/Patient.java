package com.example.shp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
@PrimaryKeyJoinColumn(name = "person_id")
public class Patient extends Person {

    private String address;

    @Column(name = "blood_type")
    private String bloodType;
    //dị ứng
    private String allergy;
}