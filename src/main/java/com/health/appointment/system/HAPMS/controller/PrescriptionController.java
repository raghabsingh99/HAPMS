package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.dto.request.PrescriptionCreateRequest;
import com.health.appointment.system.HAPMS.dto.response.PatientResponse;
import com.health.appointment.system.HAPMS.dto.response.PrescriptionResponse;
import com.health.appointment.system.HAPMS.service.PrescriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prescription")@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    @PreAuthorize("hasRole('DOCTOR')")
    public PrescriptionResponse create(@Valid@RequestBody PrescriptionCreateRequest req){
        return prescriptionService.create(req);
    }

}
