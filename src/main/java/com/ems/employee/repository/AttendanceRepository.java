package com.ems.employee.repository;
import com.ems.employee.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AttendanceRepository extends JpaRepository<Attendance,Long>{
    
}
