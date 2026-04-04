package com.kuspanova.hard_part.service;

import com.kuspanova.hard_part.EmployeeEntity;
import com.kuspanova.hard_part.dto.EmployeeDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    private List<EmployeeEntity> listEmployee = new ArrayList<>();
    public EmployeeDto createEmployee(EmployeeDto requestDto){
        EmployeeEntity entity = new EmployeeEntity();
        entity.setName(requestDto.getName());
        entity.setSurname(requestDto.getSurname());
        listEmployee.add(entity);

        EmployeeDto responseDto = new EmployeeDto();
        responseDto.setName(entity.getName());
        responseDto.setSurname(entity.getSurname());
        return  responseDto;
    }
}
