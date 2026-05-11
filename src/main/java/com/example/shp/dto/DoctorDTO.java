package com.example.shp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDTO extends PersonDTO{

    private Long id;

    @NotNull(message = "Department không được để trống")
    private Long departmentId;

    @NotBlank(message = "Education không được để trống")
    private String education;

    @NotBlank(message = "Experience không được để trống")
    private String experience;
}