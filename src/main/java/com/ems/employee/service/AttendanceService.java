package com.ems.employee.service;
import com.ems.employee.entity.Attendance;
import com.ems.employee.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceService {
   
    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository){
        this.attendanceRepository = attendanceRepository;


    }
    
    public List<Attendance> getAllAttendance(){
        return attendanceRepository.findAll();
    }

    public Attendance getAttendanceById(Long id){
        return attendanceRepository.findById(id).orElse(null);
    }

  public Attendance saveAttendance(Attendance attendance){
    return attendanceRepository.save(attendance);
  }

public void deleteAttendance(Long id){
    attendanceRepository.deleteById(id);
}

}
