package com.ems.employee.controller;

import com.ems.employee.entity.Payroll;

import com.ems.employee.service.PayrollService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {

private final PayrollService payrollService;

public PayrollController(PayrollService payrollService){

    this.payrollService = payrollService;

}


@GetMapping

public List<Payroll> getAllPayrolls(){

    return payrollService.getAllPayrolls();

}

@GetMapping("/{id}")

public Payroll getPayrollById(@PathVariable Long id){

 return payrollService.getPayrollById(id);

}


@PostMapping 

//public Payroll addPayroll(@RequestBody Payroll payroll){

 //return payrollService.savePayroll(payroll);

//}

public Payroll addPayroll(@RequestBody Payroll payroll){
    payroll.calculateNetSalary();
    return payrollService.savePayroll(payroll);
}

@PutMapping("/{id}")

public Payroll updatePayroll(@PathVariable Long id, @RequestBody Payroll payroll){

 Payroll existingPayroll = payrollService.getPayrollById(id);

if(existingPayroll == null){

return null;

}

existingPayroll.setEmployeeId(payroll.getEmployeeId());
existingPayroll.setMonth(payroll.getMonth());
existingPayroll.setYear(payroll.getYear());
existingPayroll.setBasicSalary(payroll.getBasicSalary());
existingPayroll.setAllowances(payroll.getAllowances());
existingPayroll.setDeductions(payroll.getDeductions());
existingPayroll.calculateNetSalary();

return payrollService.savePayroll(existingPayroll);


}

@DeleteMapping("/{id}") 

public String deletePayroll(@PathVariable Long id){
    payrollService.deletePayroll(id);
    return "Payroll deleted successfully";
}
    
}
