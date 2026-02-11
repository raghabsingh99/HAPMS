package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.DoctorSlotRepository;
import com.health.appointment.system.HAPMS.dto.request.DoctorWeeklyScheduleRequest;
import com.health.appointment.system.HAPMS.entity.Doctor;
import com.health.appointment.system.HAPMS.entity.DoctorSlot;
import com.health.appointment.system.HAPMS.entity.SlotStatus;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final DoctorService doctorService;
    private final DoctorSlotRepository doctorSlotRepository;

    public int generateWeeklySlots(DoctorWeeklyScheduleRequest req) throws BusinessRuleException {

        // ✅ Validate time range
        if (!req.getEndTime().isAfter(req.getStartTime())) {
            throw new BusinessRuleException("endTime must be after startTime");
        }

        Doctor doctor = doctorService.getEntity(req.getDoctorId());

        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusWeeks(req.getWeeksAhead());

        List<DoctorSlot> toSave = new ArrayList<>();

        // ✅ Iterate through dates
        for (LocalDate date = today; !date.isAfter(endDate); date = date.plusDays(1)) {

            // ✅ Only selected weekdays
            if (!req.getDays().contains(date.getDayOfWeek())) {
                continue;
            }

            LocalDateTime start = LocalDateTime.of(date, req.getStartTime());
            LocalDateTime end = LocalDateTime.of(date, req.getEndTime());

            // ✅ SAFE slot loop (NO infinite loop)
            for (LocalDateTime time = start;
                 !time.plusMinutes(req.getSlotMinutes()).isAfter(end);
                 time = time.plusMinutes(req.getSlotMinutes())) {

                DoctorSlot slot = DoctorSlot.builder()
                        .doctor(doctor)
                        .startTime(time)
                        .endTime(time.plusMinutes(req.getSlotMinutes()))
                        .status(SlotStatus.AVAILABLE)
                        .build();

                toSave.add(slot);

                // ✅ Hard safety guard
                if (toSave.size() > 10_000) {
                    throw new BusinessRuleException(
                            "Too many slots generated. Reduce weeksAhead or working hours."
                    );
                }
            }
        }

        doctorSlotRepository.saveAll(toSave);
        return toSave.size();
    }
}
