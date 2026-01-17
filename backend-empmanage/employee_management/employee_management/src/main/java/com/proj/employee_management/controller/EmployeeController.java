package com.proj.employee_management.controller;

import com.proj.employee_management.dto.EmployeeDto;
import com.proj.employee_management.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController{
    private EmployeeService employeeService;
    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
        System.out.println("Received Employee DTO: " + employeeDto);
        return new ResponseEntity<>(employeeService.createEmployee(employeeDto), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> GetEmployeeById(@PathVariable("id") Long employeeId){
        return new ResponseEntity<>(employeeService.getEmployeeById(employeeId),HttpStatus.OK);
    }
    @GetMapping()
    public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
        List<EmployeeDto> e = employeeService.getAllEmployee();
        return new ResponseEntity<>(e,HttpStatus.OK);
    }
    @PutMapping("update/{id}")
    public ResponseEntity<EmployeeDto> UpdateEmployee(@PathVariable("id")Long id,@RequestBody EmployeeDto updateEmployee){
        return new ResponseEntity<>(employeeService.updateEmployee(id,updateEmployee),HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable("id") Long Id){
        employeeService.deleteEmployeeById(Id);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}
