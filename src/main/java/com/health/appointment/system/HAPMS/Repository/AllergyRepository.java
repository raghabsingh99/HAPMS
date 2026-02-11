package com.health.appointment.system.HAPMS.Repository;

import com.health.appointment.system.HAPMS.entity.Allergy;
import org.apache.xmlbeans.impl.xb.xsdschema.All;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AllergyRepository extends JpaRepository<Allergy,Long> {
    List<Allergy> findByPatientId(Long patientId);
}
