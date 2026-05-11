package com.example.shp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

//id kép của đươn thuốc
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDetailId implements Serializable {

    @Column(name = "prescription_id") // của đơn thuốc nào
    private Long prescriptionId;

    @Column(name = "medicine_id") // thuốc nào của đơn nào
    private Long medicineId;
}
