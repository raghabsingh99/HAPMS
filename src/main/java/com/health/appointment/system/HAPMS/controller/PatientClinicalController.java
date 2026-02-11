package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.Repository.AllergyRepository;
import com.health.appointment.system.HAPMS.Repository.MedicalHistoryRepository;
import com.health.appointment.system.HAPMS.entity.Allergy;
import com.health.appointment.system.HAPMS.entity.MedicalHistoryEntry;
import com.health.appointment.system.HAPMS.entity.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/patient/clinical")
@RequiredArgsConstructor
public class PatientClinicalController {

    private final AllergyRepository allergyRepository;
    private final MedicalHistoryRepository medicalHistoryRepository;

    @GetMapping("/{patientId}/allergies")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<Allergy> allergies(@PathVariable Long patientId){
        return allergyRepository.findByPatientId(patientId);
    }

    @PostMapping("/{patientId}/allergies")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public Allergy addAllergy(@PathVariable Long patientId,@RequestBody String name){
        return allergyRepository.save(Allergy.builder()
                .patient(Patient.builder().id(patientId).build())
                .name(name)
                .build());
    }

    @GetMapping("/{patientId}/history")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<MedicalHistoryEntry> history( @PathVariable Long patientID){
        return medicalHistoryRepository.findByPatientIdOrderByEntryDateDesc(patientID);
    }

    @PostMapping("/{patientId}/history")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public MedicalHistoryEntry addHistory(
            @PathVariable Long patientId,
            @RequestBody MedicalHistoryEntry request) {

        MedicalHistoryEntry entry = MedicalHistoryEntry.builder()
                .patient(Patient.builder().id(patientId).build())
                .entryDate(
                        request.getEntryDate() != null
                                ? request.getEntryDate()
                                : LocalDate.now()
                )
                .diagnosis(request.getDiagnosis())
                .notes(request.getNotes())
                .build();

        return medicalHistoryRepository.save(entry);
    }


}
