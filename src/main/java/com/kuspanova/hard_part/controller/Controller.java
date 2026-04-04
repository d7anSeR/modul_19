package com.kuspanova.hard_part.controller;

import com.kuspanova.hard_part.dto.EmployeeDto;
import com.kuspanova.hard_part.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Controller {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add")
    ResponseEntity<EmployeeDto> addEmployee(@RequestBody EmployeeDto employee){
        EmployeeDto createdEmployee = employeeService.createEmployee(employee);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }
}
