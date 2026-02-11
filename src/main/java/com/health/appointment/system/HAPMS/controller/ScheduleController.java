package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.dto.request.DoctorWeeklyScheduleRequest;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/schedule")
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;


    @PostMapping("/doctor/weekly-slots")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public Map<String, Object> generate(@Valid@RequestBody DoctorWeeklyScheduleRequest req) throws BusinessRuleException {
        int created = scheduleService.generateWeeklySlots(req);
        return Map.of("createdSlots",created);
    }


}
