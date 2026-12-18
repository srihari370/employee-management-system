package com.ems.employee.service;

import com.ems.employee.entity.Payroll;

import com.ems.employee.repository.PayrollRepository;

import org.springframework.stereotype.Service;

import java.util.List;


@Service

public class PayrollService {

private final PayrollRepository payrollRepository;

public PayrollService(PayrollRepository payrollRepository){

    this.payrollRepository = payrollRepository;

}

public List<Payroll> getAllPayrolls(){
    return payrollRepository.findAll();

}

public Payroll getPayrollById(Long id){
    return payrollRepository.findById(id).orElse(null);

}

public Payroll savePayroll(Payroll payroll){
    return payrollRepository.save(payroll);
}

public void deletePayroll(Long id){
    payrollRepository.deleteById(id);
}

}
