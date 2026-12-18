package com.ems.employee.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;


@Entity
public class Payroll {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    
    private String month;

    private int year;

    private double basicSalary;

    private double allowances;

    private double deductions;

    private double netSalary;

    // Getters and Setters 

    public Long getId(){
        return id;
    }
      public void setId(Long id){
        this.id = id;
      }

public Long getEmployeeId(){
    return employeeId;
}

public void setEmployeeId(Long employeeId){
    this.employeeId = employeeId;

}
 
public String getMonth(){
    return month;
}

public void setMonth(String month){
    this.month = month;
}

public int getYear(){
    return year;
}

public void setYear(int year){
    this.year = year;
}
 
public double getBasicSalary(){
    return basicSalary;
}

public void setBasicSalary(double basicSalary){
    this.basicSalary = basicSalary;
}

public double getAllowances(){
    return allowances;
}

public void setAllowances(double allowances){
    this.allowances = allowances;
}

public double getDeductions(){
    return deductions;
}

public void setDeductions(double deductions){
    this.deductions = deductions;
}

public double getNetSalary(){
    return netSalary;
}

// public void setNetSalary(double netSalary){
  //  this.netSalary = netSalary;
// }

public void calculateNetSalary(){
    this.netSalary = this.basicSalary + this.allowances - this.deductions;
}
}
