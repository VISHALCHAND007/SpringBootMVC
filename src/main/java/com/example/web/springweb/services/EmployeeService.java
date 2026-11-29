package com.example.web.springweb.services;

import com.example.web.springweb.dto.EmployeeDto;
import com.example.web.springweb.entities.EmployeeEntity;
import com.example.web.springweb.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDto getEmployee(Long employeeId) {
        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).orElse(null);
        return modelMapper.map(employeeEntity, EmployeeDto.class);
    }

    public List<EmployeeDto> getAllEmployees() {
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntity ->
                        modelMapper.map(employeeEntity, EmployeeDto.class)
                )
                .collect(Collectors.toList());
    }

    public EmployeeDto createEmployee(EmployeeDto inputData) {
        EmployeeEntity inputEmployee = modelMapper.map(inputData, EmployeeEntity.class);
        EmployeeEntity savedEntity = employeeRepository.save(inputEmployee);
        return modelMapper.map(savedEntity, EmployeeDto.class);
    }
}
