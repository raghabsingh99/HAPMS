package com.health.appointment.system.HAPMS.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PrescriptionResponse {
    private Long id;
    private Long appointmentId;
    private String notes;
    private String medications;
}
