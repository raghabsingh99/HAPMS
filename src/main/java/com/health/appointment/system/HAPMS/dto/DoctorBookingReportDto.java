package com.health.appointment.system.HAPMS.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class DoctorBookingReportDto {
    private String doctorName;
    private Long bookedCount;


}
