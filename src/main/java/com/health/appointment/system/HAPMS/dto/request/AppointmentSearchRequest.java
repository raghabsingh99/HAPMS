package com.health.appointment.system.HAPMS.dto.request;

import com.health.appointment.system.HAPMS.entity.AppointmentStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentSearchRequest {
    private Long doctorId;
    private Long patientId;
    private AppointmentStatus status;
    private LocalDateTime from;
    private LocalDateTime to;
}