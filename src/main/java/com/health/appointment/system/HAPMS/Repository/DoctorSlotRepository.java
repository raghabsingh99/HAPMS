package com.health.appointment.system.HAPMS.Repository;

import com.health.appointment.system.HAPMS.entity.DoctorSlot;
import com.health.appointment.system.HAPMS.entity.SlotStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DoctorSlotRepository extends JpaRepository<DoctorSlot,Long> {
    List<DoctorSlot> findByDoctorIdAndStatus(Long doctorId, SlotStatus status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from DoctorSlot s where s.id = :id")
    Optional<DoctorSlot> findByIdForUpdate(@Param("id") Long id);

}
