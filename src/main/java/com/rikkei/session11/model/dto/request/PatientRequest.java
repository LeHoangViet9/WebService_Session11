package com.rikkei.session11.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientRequest {
    @NotBlank(message = "Không được để trống")
    private String fullName;
    @NotBlank(message = "Không được để trống")
    @Min(1)
    private Integer age;
}
