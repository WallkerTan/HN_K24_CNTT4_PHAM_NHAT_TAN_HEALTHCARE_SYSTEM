package com.example.shp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO extends PersonDTO {

    private Long id;

    @NotBlank(message = "Địa chỉ không được để trống")
    @Size(max = 255, message = "Địa chỉ không được vượt quá 255 ký tự")
    private String address;

    @NotBlank(message = "Nhóm máu không được để trống")
    private String bloodType;

    @Size(max = 255, message = "Thông tin dị ứng không được vượt quá 255 ký tự")
    private String allergy;
}