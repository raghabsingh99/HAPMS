package com.health.appointment.system.HAPMS.dto.response;

import com.health.appointment.system.HAPMS.entity.AppointmentStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AppointmentResponse {
    private Long id;
    private LocalDateTime appointmentDateTime;
    private AppointmentStatus status;
    private Long patientId;
    private String patientName;
    private Long doctorId;
    private String doctorName;
}