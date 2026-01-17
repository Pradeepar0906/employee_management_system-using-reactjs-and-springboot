package com.proj.employee_management.mapper;

import com.proj.employee_management.dto.EmployeeDto;
import com.proj.employee_management.entity.Employee;

public class

EmployeeMapper {
    // fetching data from database
    public static EmployeeDto mapToEmployeeDto(Employee employee){
            return new EmployeeDto(
                    employee.getId(),
                    employee.getFirstname(),
                    employee.getLastname(),
                    employee.getEmail(),
                    employee.getPno()
            );
    }
    //for save data in database
    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstname(),
                employeeDto.getLastname(),
                employeeDto.getEmail(),
                employeeDto.getPno()
        );
    }
}
