package com.health.appointment.system.HAPMS.dto.request;

import jakarta.mail.search.SearchTerm;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

@Data
public class DoctorWeeklyScheduleRequest {
    @NotNull private Long doctorId;

    @NotEmpty private Set<DayOfWeek> days;
    @NotNull private LocalTime startTime;
    @NotNull private LocalTime endTime;

    @Min(5)@Max(100) private int slotMinutes = 30;
    @Min(1) @Max(24)
    private int weeksAhead = 4;
}
