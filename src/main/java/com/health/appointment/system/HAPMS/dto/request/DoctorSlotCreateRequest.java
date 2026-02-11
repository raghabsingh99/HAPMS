package com.health.appointment.system.HAPMS.dto.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DoctorSlotCreateRequest {
    private Long doctorId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
