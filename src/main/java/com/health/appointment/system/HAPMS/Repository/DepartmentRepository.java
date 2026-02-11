package com.health.appointment.system.HAPMS.Repository;

import com.health.appointment.system.HAPMS.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {
}
