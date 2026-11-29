package com.example.web.springweb.controllers;

import com.example.web.springweb.dto.EmployeeDto;
import com.example.web.springweb.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public EmployeeDto getEmployee(@PathVariable Long employeeId) {
        return employeeService.getEmployee(employeeId);
    }

    /// Request Param
    @GetMapping
    public List<EmployeeDto> getAllEmployees(@RequestParam(required = false) Integer id,
                                             @RequestParam(required = false) Boolean sortByAge) {
        return employeeService.getAllEmployees();
    }

    /// post
    @PostMapping
    public EmployeeDto createEmployee(@RequestBody EmployeeDto inputData) {
        return employeeService.createEmployee(inputData);
    }

    /// put
    @PutMapping
    public String updateEmployee() {
        return "update:: put";
    }
}
