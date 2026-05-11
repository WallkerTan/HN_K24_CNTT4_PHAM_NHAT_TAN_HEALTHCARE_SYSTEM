package com.example.shp.model;

import jakarta.persistence.*;
import lombok.*;

//chi tiết đươn thuốc
@Entity
@Table(name = "prescription_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDetail {

    @EmbeddedId
    private PrescriptionDetailId id;

    @ManyToOne
    @MapsId("prescriptionId")
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

    @ManyToOne
    @MapsId("medicineId")
    @JoinColumn(name = "medicine_id")
    private Medicine medicine;

    private Integer quantity;
}