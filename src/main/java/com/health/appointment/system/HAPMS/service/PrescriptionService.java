package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.AppointmentRepository;
import com.health.appointment.system.HAPMS.Repository.PrescriptionRepository;
import com.health.appointment.system.HAPMS.dto.request.PrescriptionCreateRequest;
import com.health.appointment.system.HAPMS.dto.response.PrescriptionResponse;
import com.health.appointment.system.HAPMS.entity.Appointment;
import com.health.appointment.system.HAPMS.entity.AppointmentStatus;
import com.health.appointment.system.HAPMS.entity.Prescription;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final AppointmentRepository appointmentRepository;
    private final PrescriptionRepository prescriptionRepository;

    public PrescriptionResponse create(PrescriptionCreateRequest req){

        Appointment appointment = appointmentRepository.findById(req.getAppointmentId()).orElseThrow(()->
                new NotFoundException("Appoint not found" + req.getAppointmentId()));

        if(appointment.getStatus() != AppointmentStatus.COMPLETED){
            new BusinessRuleException("Prescription allowed only for completed appointment");
        }
        prescriptionRepository.findByAppointmentId(appointment.getId()).ifPresent(p -> {
            try {
                throw new BusinessRuleException("Prescription already exists for appointment: " + appointment.getId());
            } catch (BusinessRuleException e) {
                throw new RuntimeException(e);
            }
        });

        Prescription saved = Prescription.builder()
                .appointment(appointment)
                .notes(req.getNotes())
                .medications(req.getMedications())
                .build();
        prescriptionRepository.save(saved);

        return PrescriptionResponse.builder()
                .id(saved.getId())
                .appointmentId(appointment.getId())
                .notes(saved.getNotes())
                .medications(saved.getMedications())
                .build();

    }
}
