package com.proj.employee_management.service;

import com.proj.employee_management.dto.EmployeeDto;
import com.proj.employee_management.entity.Employee;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId);
    List<EmployeeDto> getAllEmployee();
    EmployeeDto updateEmployee(Long id,EmployeeDto updateEmployee);
    void deleteEmployeeById(Long Id);
}
