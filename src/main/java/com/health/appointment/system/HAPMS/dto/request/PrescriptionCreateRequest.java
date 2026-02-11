package com.health.appointment.system.HAPMS.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PrescriptionCreateRequest {
    @NotNull private Long appointmentId;
    @NotBlank private String notes;
    @NotBlank private String medications;
}