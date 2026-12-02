package com.example.web.springweb.services;

import com.example.web.springweb.dto.EmployeeDto;
import com.example.web.springweb.entities.EmployeeEntity;
import com.example.web.springweb.exceptions.ResourceNotFoundException;
import com.example.web.springweb.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDto> getEmployeeById(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class)
                );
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

    public EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto employeeDto) {
        boolean exists = checkIfEmployeeExists(employeeId);
        if (!exists) return null;

        EmployeeEntity employeeEntity = modelMapper.map(employeeDto, EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDto.class);
    }

    public boolean checkIfEmployeeExists(Long employeeId) {
        boolean result = employeeRepository.existsById(employeeId);
        if(!result) throw new ResourceNotFoundException("Employee not found with employee Id: "+ employeeId);
        return true;
    }

    public boolean deleteEmployeeById(Long employeeId) {
        boolean exists = checkIfEmployeeExists(employeeId);
        if (!exists) return false;

        employeeRepository.deleteById(employeeId);
        return true;
    }

    public EmployeeDto patchEmployeeById(Long employeeId, Map<String, Object> updates) {
        boolean exists = checkIfEmployeeExists(employeeId);
        if (!exists) return null;

        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).orElse(null);
        if (employeeEntity == null) {
            return null;
        }

        updates.forEach((key, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(EmployeeEntity.class, key);
            //make field accessible
            if (fieldToBeUpdated != null) {
                fieldToBeUpdated.setAccessible(true);
                ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
            }
        });
        EmployeeEntity savedEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEntity, EmployeeDto.class);
    }
}

