package com.health.appointment.system.HAPMS.Repository;

import com.health.appointment.system.HAPMS.entity.MedicalHistoryEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicalHistoryRepository extends JpaRepository<MedicalHistoryEntry,Long> {
    List<MedicalHistoryEntry> findByPatientIdOrderByEntryDateDesc(Long patientId);

}
