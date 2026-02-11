package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.dto.request.PatientCreateRequest;
import com.health.appointment.system.HAPMS.dto.response.PatientResponse;
import com.health.appointment.system.HAPMS.entity.Patient;
import com.health.appointment.system.HAPMS.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public PatientResponse create(@Valid @RequestBody PatientCreateRequest req){
        return patientService.create(req);
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public Patient getEntity(@PathVariable Long id){
        return patientService.getEntity(id);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<PatientResponse> getALl(){
        return patientService.getAllPatient();
    }

    @GetMapping("/paged")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public Page<PatientResponse> getAlPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String dir
    ){
        return patientService.getAllPaged(page,size,sortBy,dir);
    }


}
