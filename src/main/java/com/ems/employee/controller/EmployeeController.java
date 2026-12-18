package com.ems.employee.controller;
import com.ems.employee.entity.Employee;
import com.ems.employee.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    // Get all employees

    @GetMapping
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    // Get employee by ID

    @GetMapping("/{id}")

    public Employee getEmployeeById(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }
   
   // Add employee
   @PostMapping
   public Employee addEmployee(@RequestBody Employee employee){
    return employeeService.saveEmployee(employee);
   }

   // Delete Employee

   @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
      
    // update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,@RequestBody Employee employee){
        Employee existingEmployee = employeeService.getEmployeeById(id);
         if(existingEmployee == null){
            return null;
         }
         existingEmployee.setName(employee.getName());
         existingEmployee.setEmail(employee.getEmail());
         existingEmployee.setDepartment(employee.getDepartment());
         existingEmployee.setSalary(employee.getSalary());
         return employeeService.saveEmployee(existingEmployee);
    }

   }


