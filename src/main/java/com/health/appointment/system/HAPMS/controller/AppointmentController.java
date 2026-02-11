package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.dto.DoctorBookingReportDto;
import com.health.appointment.system.HAPMS.dto.request.AppointmentRequest;
import com.health.appointment.system.HAPMS.dto.request.AppointmentSearchRequest;
import com.health.appointment.system.HAPMS.dto.request.AppointmentStatusUpdateRequest;
import com.health.appointment.system.HAPMS.dto.response.AppointmentResponse;
import com.health.appointment.system.HAPMS.entity.AppointmentStatus;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public AppointmentResponse createAppointment(@Valid@RequestBody AppointmentRequest request) throws BusinessRuleException {
        return appointmentService.book(request);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public AppointmentResponse getById(@PathVariable Long id){
        return appointmentService.getById(id);
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<AppointmentResponse> getStatus(@PathVariable AppointmentStatus status){
        return appointmentService.getByStatus(status);
    }

    @GetMapping("/reports/booked-per-doctor")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<DoctorBookingReportDto> reportBookedPerDoctor(){
        return appointmentService.reportBookedCountPerDoctor();
    }
    @PatchMapping("/{appointmentId}/status")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public AppointmentResponse update(@PathVariable Long appointmentId,@Valid@RequestBody AppointmentStatusUpdateRequest req) throws BusinessRuleException {
        return appointmentService.updateStatus(appointmentId,req.getStatus());
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<AppointmentResponse> search (@RequestBody AppointmentSearchRequest req){
        return appointmentService.search(req);
    }

}
