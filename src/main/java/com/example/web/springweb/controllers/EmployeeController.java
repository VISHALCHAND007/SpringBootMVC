package com.example.web.springweb.controllers;

import com.example.web.springweb.dto.EmployeeDto;
import com.example.web.springweb.exceptions.ResourceNotFoundException;
import com.example.web.springweb.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    /// for now till we don't create the service layer
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /// Path Variable
    @GetMapping(value = "/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long employeeId) {
        return employeeService.getEmployeeById(employeeId)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with Id: "+employeeId));
    }

//    @ExceptionHandler(NoSuchElementException.class)
//    public ResponseEntity<String> employeeNotFound(NoSuchElementException noSuchElementException) {
//        return new ResponseEntity<>(noSuchElementException.getMessage(), HttpStatus.NOT_FOUND);
//    }

    /// Request Param
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(@RequestParam(required = false) Integer id, @RequestParam(required = false) Boolean sortByAge) {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    /// post
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody @Valid EmployeeDto inputData) {
        return new ResponseEntity<>(employeeService.createEmployee(inputData), HttpStatus.CREATED);
    }

    /// put
    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@PathVariable Long employeeId, @Valid @RequestBody EmployeeDto employeeDto) {
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId, employeeDto));
    }

    @DeleteMapping(path = "/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long employeeId) {
        boolean deleted = employeeService.deleteEmployeeById(employeeId);
        if(!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(true);
    }

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> patchEmployeeById(@PathVariable Long employeeId, @RequestBody Map<String, Object> updates) {
        EmployeeDto employeeDto = employeeService.patchEmployeeById(employeeId, updates);
        if(employeeDto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDto);
    }
}
