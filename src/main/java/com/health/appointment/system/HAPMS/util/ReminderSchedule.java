package com.health.appointment.system.HAPMS.util;

import com.health.appointment.system.HAPMS.Repository.AppointmentRepository;
import com.health.appointment.system.HAPMS.entity.Appointment;
import com.health.appointment.system.HAPMS.entity.AppointmentStatus;
import com.health.appointment.system.HAPMS.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReminderSchedule {
    private final AppointmentRepository appointmentRepository;
    private final NotificationService notificationService;

    @Scheduled(cron = "0 */5 * * * *")
    public void remindUpcoming(){
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime from = now.plusHours(24).minusMinutes(2);
        LocalDateTime to = now.plusHours(24).plusMinutes(2);

        List<Appointment> appts = appointmentRepository.findBookedBetween(
                AppointmentStatus.BOOKED,
                from,
                to
        );

        for(Appointment appointment : appts){
            String email = appointment.getPatient().getEmail();
            notificationService.sendAppointmentBooked(email,
                    "Reminder: you have appointment at: "+ appointment.getAppointmentDateTime());
        }
        log.info("Reminder job created {} appointments", appts.size());
    }

}
