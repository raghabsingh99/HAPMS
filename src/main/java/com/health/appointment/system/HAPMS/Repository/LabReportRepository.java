package com.health.appointment.system.HAPMS.Repository;

import com.health.appointment.system.HAPMS.entity.LabReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabReportRepository extends JpaRepository<LabReport,Long> {
    List<LabReport> findByPatientId(Long patientId);
}
