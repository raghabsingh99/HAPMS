package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.AppointmentRepository;
import com.health.appointment.system.HAPMS.Repository.DoctorSlotRepository;
import com.health.appointment.system.HAPMS.dto.DoctorBookingReportDto;
import com.health.appointment.system.HAPMS.dto.request.AppointmentRequest;
import com.health.appointment.system.HAPMS.dto.request.AppointmentSearchRequest;
import com.health.appointment.system.HAPMS.dto.request.AppointmentStatusUpdateRequest;
import com.health.appointment.system.HAPMS.dto.response.AppointmentResponse;
import com.health.appointment.system.HAPMS.entity.*;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.BufferOverflowException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorService doctorService;
    private final PatientService patientService;
    private final DoctorSlotService doctorSlotService;
    private final NotificationService notificationService;
    private final DoctorSlotRepository doctorSlotRepository;
    private final AppointmentSearchSpec appointmentSearchSpec;

    public AppointmentResponse book(AppointmentRequest req) throws BusinessRuleException {
        DoctorSlot slot = doctorSlotRepository.findByIdForUpdate(req.getSlotId())
                .orElseThrow(()-> new BusinessRuleException("SLot not found" + req.getSlotId()));

        if (slot.getStatus() != SlotStatus.AVAILABLE) {
            throw new BusinessRuleException("Slot is not available");
        }

        Doctor doctor = slot.getDoctor();
        Patient patient = patientService.getEntity(req.getPatientId());

        LocalDateTime appTime = slot.getStartTime();
        LocalDateTime pStart = appTime.minusMinutes(30);
        LocalDateTime eEnd = appTime.plusMinutes(30);

        boolean patientConflict = !appointmentRepository.findByPatientIdAndAppointmentDateTimeBetween(
                patient.getId(), pStart,eEnd).isEmpty();
        if(patientConflict){
            throw new BusinessRuleException("Patient already have a nearby appointment around");
        }

        //Doctor daily limit
        LocalDate day = appTime.toLocalDate();
        LocalDateTime dStart = day.atStartOfDay();
        LocalDateTime dEnd = day.atTime(23,59,59);

        long doctorCount = appointmentRepository.countByDoctorIdAndAppointmentDateTimeBetween(
                doctor.getId(), dStart,dEnd);
        if(doctorCount > 0 && doctorCount >= doctor.getDailyLimit()){
            throw new BusinessRuleException("Doctor reached daily limit" + day);
        }
        if(appointmentRepository.countOverlap(doctor.getId(),AppointmentStatus.BOOKED, dStart,dEnd)){
            throw new BusinessRuleException("Doctor already has an overlapping appointment");
        }

        Appointment saved = appointmentRepository.save(Appointment.builder()
                .appointmentDateTime(appTime)
                .status(AppointmentStatus.BOOKED)
                .doctor(doctor)
                .patient(patient)
                .build()
        );

        doctorSlotService.markedBooked(slot);
        notificationService.sendAppointmentBooked(patient.getEmail(),
                "Your appointment is booked for "+ saved.getAppointmentDateTime());
        return toResponse(saved);
    }

    public AppointmentResponse getById(Long id){
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(()->
                new NotFoundException("Appointment not found" +id));
        return toResponse(appointment);
    }

    public List<AppointmentResponse> getByStatus(AppointmentStatus status){
        return appointmentRepository.findByStatus(status).stream().map(this::toResponse).toList();
    }

    // STREAM API REPORT: Count appointments per doctor name for BOOKED
    public List<DoctorBookingReportDto> reportBookedCountPerDoctor(){
        return appointmentRepository.findByStatus(AppointmentStatus.BOOKED).stream()
                .collect(Collectors.groupingBy(a->a.getDoctor().getName(),Collectors.counting()))
                .entrySet().stream()
                .sorted((e1,e2)-> Long.compare(e2.getValue(),e1.getValue()))
                .map(e-> new DoctorBookingReportDto(
                        e.getKey(),
                        e.getValue()
                ))
                .toList();
    }


    private AppointmentResponse toResponse(Appointment saved) {
        return  AppointmentResponse.builder()
                .id(saved.getId())
                .appointmentDateTime(saved.getAppointmentDateTime())
                .status(saved.getStatus())
                .doctorId(saved.getDoctor().getId())
                .patientId(saved.getPatient().getId())
                .doctorName(saved.getDoctor().getName())
                .build();

    }

    public AppointmentResponse updateStatus(Long appointmentId, AppointmentStatus newStatus) throws BusinessRuleException {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(()-> new NotFoundException("Appointment not found" + appointmentId));

        if(appointment.getStatus() != AppointmentStatus.BOOKED){
            throw new BusinessRuleException("Only Booked Appointment can be updated" +appointment.getStatus());

        }
        appointment.setStatus(newStatus);
        Appointment saved = appointmentRepository.save(appointment);
        return toResponse(saved);
    }

    public List<AppointmentResponse> search(AppointmentSearchRequest req){
        return appointmentRepository.findAll(AppointmentSearchSpec.build(req))
                .stream()
                .map(this::toResponse)
                .toList();
    }
}
