package com.health.appointment.system.HAPMS.Repository;

import com.health.appointment.system.HAPMS.entity.Appointment;
import com.health.appointment.system.HAPMS.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription,Long> {

    Optional<Prescription> findByAppointmentId(Long appointmentId);
}
