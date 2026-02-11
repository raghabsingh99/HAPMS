package com.health.appointment.system.HAPMS.dto.request;

import com.health.appointment.system.HAPMS.entity.AppointmentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AppointmentStatusUpdateRequest {
    @NotNull
    private AppointmentStatus status;
}
