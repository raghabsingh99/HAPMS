package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.DoctorRepository;
import com.health.appointment.system.HAPMS.entity.Doctor;
import com.health.appointment.system.HAPMS.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public Doctor getEntity(Long doctorId){
        return doctorRepository.findById(doctorId).orElseThrow(()-> new NotFoundException("Doctor with id not found" +doctorId));
    }
}
