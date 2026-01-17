package com.proj.employee_management.service;

import com.proj.employee_management.dto.EmployeeDto;
import com.proj.employee_management.entity.Employee;
import com.proj.employee_management.exception.ResourceNotFoundException;
import com.proj.employee_management.mapper.EmployeeMapper;
import com.proj.employee_management.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class EmployeeServiceImple implements EmployeeService{

    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        System.out.println("Service received DTO: " + employeeDto);
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee createEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(createEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee e = employeeRepository.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee is not found with given id :"+employeeId));
        return EmployeeMapper.mapToEmployeeDto(e);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream().map((employee) ->EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto updateEmployee) {
        Employee e = employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee is not exist with given id:"+id));
        e.setFirstname(updateEmployee.getFirstname());
        e.setLastname(updateEmployee.getLastname());
        e.setEmail(updateEmployee.getEmail());
        e.setPno(updateEmployee.getPno());
        return EmployeeMapper.mapToEmployeeDto(employeeRepository.save(e));
    }

    @Override
    public void deleteEmployeeById(Long Id) {
        Employee E =employeeRepository.findById(Id).orElseThrow(() -> new ResourceNotFoundException("employee not exist with these id:" + Id));
        employeeRepository.deleteById(Id);
    }
}

