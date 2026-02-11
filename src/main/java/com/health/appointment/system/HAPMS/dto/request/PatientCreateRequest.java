package com.health.appointment.system.HAPMS.dto.request;

import lombok.Data;
import jakarta.validation.constraints.*;
@Data
public class PatientCreateRequest {
    @NotBlank private String name;
    @Min(0) @Max(130) private int age;
    @Email private String email;
    private String phone;

}
