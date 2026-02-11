package com.health.appointment.system.HAPMS.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {

    @Async
    public void sendAppointmentBooked(String toEmail,String message){
        log.info(" Notification to {} => {} ",toEmail,message);
    }
}
