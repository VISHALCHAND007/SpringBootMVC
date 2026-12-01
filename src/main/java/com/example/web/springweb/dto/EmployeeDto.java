package com.example.web.springweb.dto;

import com.example.web.springweb.annotations.RoleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeDto {
    Long id;
    @NotEmpty(message = "Name is required")
    @Size(min = 3, max = 30, message = "Name should be in range: [3, 30]")
    String name;

    @Max(value = 70, message = "Age cannot be more than 70.")
    @Min(value = 18, message = "Age cannot be less than 18.")
    Integer age;

    @NotEmpty(message = "Email is required")
    @Email
    String email;

    @NotEmpty(message = "Role is required")
//    @Pattern(regexp = "^(USER|ADMIN)$", message = "Role can be USER or ADMIN") -> Creating a custom annotation for the same
    @RoleValidation
    String role;

    @Positive
    @DecimalMin(value = "100")
    @DecimalMax(value = "100000")
    @Digits(integer = 6, fraction = 2, message = "Salary can be in form: XXXXXX.XX")
    Double salary;

    @PastOrPresent
    LocalDate dateOfJoining;

    @AssertTrue(message = "Only active employees can be added")
    Boolean isActive;
}
