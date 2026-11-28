package com.example.web.springweb.controllers;

import com.example.web.springweb.entities.EmployeeEntity;
import com.example.web.springweb.repositories.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    /// for now till we don't create the service layer
    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    /// Path Variable
    @GetMapping(value = "/{employeeId}")
//    public EmployeeDto getEmployee(@PathVariable Long employeeId) {
    public EmployeeEntity getEmployee(@PathVariable Long employeeId) {
        return repository.findById(employeeId).orElse(null);
    }

    /// Request Param
    @GetMapping
    public List<EmployeeEntity> getAllEmployees(@RequestParam(required = false) Integer id,
                                                @RequestParam(required = false) Boolean sortByAge) {
//        return "Filters: " + id + " " + sortByAge;
        return repository.findAll();
    }

    /// post
    @PostMapping
//    public EmployeeEntity createEmployee(@RequestBody EmployeeDto inputData) {
    public EmployeeEntity createEmployee(@RequestBody EmployeeEntity inputData) {
        return repository.save(inputData);
    }

    /// put
    @PutMapping
    public String updateEmployee() {
        return "update:: put";
    }
}
