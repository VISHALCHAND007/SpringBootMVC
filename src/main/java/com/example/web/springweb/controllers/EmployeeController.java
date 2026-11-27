package com.example.web.springweb.controllers;

import com.example.web.springweb.dto.EmployeeDto;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    /// Path Variable
    @GetMapping(value = "/{employeeId}")
    public EmployeeDto getEmployee(@PathVariable Long employeeId) {
        return new EmployeeDto(
                employeeId,
                "Vishal Chand",
                "sam.chand96@ymail.in",
                LocalDate.of(1996, 2, 26),
                false
        );
    }

    /// Request Param
    @GetMapping
    public String getAllEmployees(@RequestParam(required = false) int id,
                                  @RequestParam(required = false) Boolean sortByAge) {
        return "Filters: " + id + " " + sortByAge;
    }

    ///post
    @PostMapping
    public EmployeeDto createEmployee(@RequestBody EmployeeDto inputData) {
        return inputData;
    }

    ///put
    @PutMapping
    public String updateEmployee() {
        return "update:: put";
    }
}
