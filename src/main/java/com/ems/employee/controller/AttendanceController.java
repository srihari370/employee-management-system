package com.ems.employee.controller;
import com.ems.employee.entity.Attendance;
import com.ems.employee.service.AttendanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/attendance")

public class AttendanceController {


    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService){
        this.attendanceService = attendanceService;
    }

 @GetMapping
 public List<Attendance> getAllAttendance(){
    return attendanceService.getAllAttendance();
 }

@GetMapping("/{id}")

public Attendance getAttendanceById(@PathVariable Long id){
    return attendanceService.getAttendanceById(id);
}

@PostMapping

public Attendance addAttendance(@RequestBody Attendance attendance){
    return attendanceService.saveAttendance(attendance);
}

@PutMapping("/{id}")

public Attendance updateAttendance(@PathVariable Long id, @RequestBody Attendance attendance){
    Attendance existingAttendance = attendanceService.getAttendanceById(id);

    if(existingAttendance == null){
        return null;
    }

existingAttendance.setEmployeeId(attendance.getEmployeeId());
existingAttendance.setAttendanceDate(attendance.getAttendanceDate());
existingAttendance.setStatus(attendance.getStatus());

return attendanceService.saveAttendance(existingAttendance);

}


@DeleteMapping("/{id}")

public String deleteAttendance(@PathVariable Long id){
    attendanceService.deleteAttendance(id);
    return "Attendance deleted successfully";
}
    
}
