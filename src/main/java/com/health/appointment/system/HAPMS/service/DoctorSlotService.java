package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.DoctorSlotRepository;
import com.health.appointment.system.HAPMS.dto.request.DoctorSlotCreateRequest;
import com.health.appointment.system.HAPMS.entity.Doctor;
import com.health.appointment.system.HAPMS.entity.DoctorSlot;
import com.health.appointment.system.HAPMS.entity.SlotStatus;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.el.lang.ELArithmetic;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorSlotService {
    private final DoctorSlotRepository doctorSlotRepository;
    private final DoctorService doctorService;

    public DoctorSlot create(DoctorSlotCreateRequest request) throws BusinessRuleException {
        if(!request.getEndTime().isAfter(request.getStartTime())){
            throw new BusinessRuleException("endTime must be after start time");
        }
        Doctor doctor = doctorService.getEntity(request.getDoctorId());
        DoctorSlot slot = DoctorSlot.builder()
                .doctor(doctor)
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .status(SlotStatus.AVAILABLE)
                .build();

        return doctorSlotRepository.save(slot);

    }

    public DoctorSlot getAvailableSlot(Long slotId) throws BusinessRuleException {
        DoctorSlot slot = doctorSlotRepository.findById(slotId)
                .orElseThrow(()-> new NotFoundException("Doctor slot not found"));

        if(slot.getStatus() !=SlotStatus.AVAILABLE){
            throw new BusinessRuleException("Slot is not available");
        }
        return slot;
    }

    public List<DoctorSlot> getAvailableSlots(Long doctorId){
        return doctorSlotRepository.findByDoctorIdAndStatus(doctorId,SlotStatus.AVAILABLE);
    }

    public void markedBooked(DoctorSlot slot){
        slot.setStatus(SlotStatus.BOOKED);
        doctorSlotRepository.save(slot);
    }
}
