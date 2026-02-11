package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.dto.request.AppointmentSearchRequest;
import com.health.appointment.system.HAPMS.entity.Appointment;
import io.micrometer.core.instrument.Statistic;
import jdk.dynalink.beans.StaticClass;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.criteria.Predicate;

public class AppointmentSearchSpec {

    public static Specification<Appointment> build(AppointmentSearchRequest req){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (req.getDoctorId() != null)
                predicates.add(cb.equal(root.get("doctor").get("id"), req.getDoctorId()));

            if (req.getPatientId() != null)
                predicates.add(cb.equal(root.get("patient").get("id"), req.getPatientId()));

            if (req.getStatus() != null)
                predicates.add(cb.equal(root.get("status"), req.getStatus()));

            if (req.getFrom() != null)
                predicates.add(cb.greaterThanOrEqualTo(root.get("startTime"), req.getFrom()));

            if (req.getTo() != null)
                predicates.add(cb.lessThanOrEqualTo(root.get("endTime"), req.getTo()));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
