package com.kuspanova.hard_part.controller;

import com.kuspanova.hard_part.dto.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Controller {
    @PostMapping("/add")
    ResponseEntity<Employee> addEmployee(@RequestBody Employee employee){
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }
}
