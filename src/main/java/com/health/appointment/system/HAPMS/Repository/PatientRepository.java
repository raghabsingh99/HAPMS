package com.health.appointment.system.HAPMS.Repository;

import com.health.appointment.system.HAPMS.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
    Page<Patient> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
