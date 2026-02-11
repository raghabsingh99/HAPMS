package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.PatientRepository;
import com.health.appointment.system.HAPMS.dto.request.PatientCreateRequest;
import com.health.appointment.system.HAPMS.dto.response.PatientResponse;
import com.health.appointment.system.HAPMS.entity.Patient;
import com.health.appointment.system.HAPMS.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientResponse create(PatientCreateRequest request){
        Patient patient = Patient.builder()
                .name(request.getName())
                .age(request.getAge())
                .email(request.getEmail())
                .phone(request.getPhone())
                .build();
        Patient saved = patientRepository.save(patient);
        return toResponse(saved);
    }

    public Patient getEntity(Long id){
        return patientRepository.findById(id).orElseThrow(()->
                new NotFoundException("Patient with the Id not found"+ id));
    }

    public List<PatientResponse> getAllPatient(){
        return patientRepository.findAll().stream().map(this::toResponse).toList();

    }

    private PatientResponse toResponse(Patient saved) {
        return PatientResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .age(saved.getAge())
                .phone(saved.getPhone())
                .email(saved.getEmail())
                .build();
    }

    public Page<PatientResponse> getAllPaged(int page,int size,String sortBy,String dir){
        Sort sort = dir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page,size,sort);
        return patientRepository.findAll(pageable).map(this::toResponse);

    }
}
