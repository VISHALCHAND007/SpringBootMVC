package com.example.web.springweb.dto;

import java.time.LocalDate;

public class EmployeeDto {
    final Long id;
    final String name;
    final String email;
    final LocalDate dateOfJoining;
    final Boolean isActive;

    public EmployeeDto(Long id, String name, String email, LocalDate dateOfJoining, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.dateOfJoining = dateOfJoining;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public Boolean getActive() {
        return isActive;
    }
}
