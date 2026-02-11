package com.health.appointment.system.HAPMS.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PatientResponse {
    private Long id;
    private String name;
    private int age;
    private String email;
    private String phone;
}