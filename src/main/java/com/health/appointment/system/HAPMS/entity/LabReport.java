package com.health.appointment.system.HAPMS.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LabReport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;
    private Long appointmentId;

    private String originalFileName;
    private String storedFileName;
    private String contentType;
    private long size;

    private Instant uploadedAt = Instant.now();
}