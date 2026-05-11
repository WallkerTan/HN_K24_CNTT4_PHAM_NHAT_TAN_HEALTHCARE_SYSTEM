package com.example.shp.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicineDTO {

    private Long id;

    @NotBlank(message = "Tên thuốc không được để trống")
    @Size(min = 2, max = 100, message = "Tên thuốc phải từ 2 - 100 ký tự")
    private String name;

    @NotNull(message = "Giá thuốc không được để trống")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Giá thuốc phải lớn hơn 0")
    private Double price;
}