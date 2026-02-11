package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.dto.request.DoctorSlotCreateRequest;
import com.health.appointment.system.HAPMS.entity.DoctorSlot;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.service.DoctorSlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.apache.el.lang.ELArithmetic;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/slots")
@RequiredArgsConstructor
public class DoctorSlotController {
    private final DoctorSlotService doctorSlotService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public DoctorSlot create(@Valid @RequestBody DoctorSlotCreateRequest request) throws BusinessRuleException {
        return doctorSlotService.create(request);
    }

    @GetMapping("doctor/{doctorId}/available")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<DoctorSlot> available(@PathVariable Long doctorId){
        return doctorSlotService.getAvailableSlots(doctorId);
    }

    @GetMapping("doctor/{slotId}/available")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public DoctorSlot getAvailableSlot(@PathVariable Long slotId) throws BusinessRuleException {
        return doctorSlotService.getAvailableSlot(slotId);
    }
}
