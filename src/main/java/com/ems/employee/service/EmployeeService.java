package com.ems.employee.service;
import org.springframework.stereotype.Service;
import com.ems.employee.entity.Employee;
import com.ems.employee.repository.EmployeeRepository;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){

        this.employeeRepository = employeeRepository;
    }

    // Get all employees

    public List<Employee> getAllEmployees(){
         
        return employeeRepository.findAll();
    }
    
    // Get employee by ID

    public Employee getEmployeeById(Long id){

         return employeeRepository.findById(id).orElse(null);

    }

    // save employee

    public Employee saveEmployee(Employee employee){

        return employeeRepository.save(employee); 

    }

    // delete employee

    public void deleteEmployee(Long id){

       employeeRepository.deleteById(id);

    }

}
