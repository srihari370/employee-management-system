package com.ems.employee.controller;

import com.ems.employee.entity.Department;
import com.ems.employee.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    
private final DepartmentService departmentService;

public DepartmentController(DepartmentService departmentService){

    this.departmentService = departmentService;
}

@GetMapping

public List<Department> getAllDepartments(){
    return departmentService.getAllDepartments();
}

@GetMapping("/{id}")

public Department getDepartmentById(@PathVariable Long id){

return departmentService.getDepartmentById(id);

}

@PostMapping

public Department addDepartment(@RequestBody Department department){
 
    return departmentService.saveDepartment(department);

}

@DeleteMapping("/{id}")

public String deleteDepartment(@PathVariable Long id){
 
    departmentService.deleteDepartment(id);

    return "Department deleted successfully";

}

@PutMapping("/{id}")

public Department updateDepartment(@PathVariable Long id, @RequestBody Department department){

  Department existingDepartment = departmentService.getDepartmentById(id);

  if(existingDepartment == null){


    return null;

  }

  existingDepartment.setName(department.getName());
  existingDepartment.setDescription(department.getDescription());

  return departmentService.saveDepartment(existingDepartment);

}
}
