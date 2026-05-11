package com.example.shp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {

    private Long id;

    @NotBlank(message = "Tên khoa không được để trống")
    @Size(min = 2, max = 100, message = "Tên khoa phải từ 2 - 100 ký tự")
    private String name;

    @NotNull(message = "Trạng thái hoạt động không được để trống")
    private Boolean isActive;
}