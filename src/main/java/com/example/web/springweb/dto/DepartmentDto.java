package com.example.web.springweb.dto;

import com.example.web.springweb.annotations.PasswordValidation;
import com.example.web.springweb.annotations.PrimeValidation;
import jakarta.validation.constraints.*;
import lombok.*;

import javax.swing.*;
import java.time.LocalDateTime;

@Data
@ToString
@Getter
@Setter
@NoArgsConstructor
public class DepartmentDto {
    @Null(message = "You cannot pass id at your end.")
    private Long id;
    @Pattern(regexp = "^(COMMERCE|IT|SCIENCE)$", message = "Title can be either COMMERCE, IT OR SCIENCE.")
    private String title;
    @AssertTrue(message = "Department must be active.")
    private boolean isActive;

    @NotNull(message = "Password must be set.")
    @PasswordValidation
    private String password;

    @PrimeValidation
    @Positive(message = "Prime number must be positive.")
    private int primeNum;
    @Null(message = "You cannot pass createdAt.")
    private LocalDateTime createdAt;

    public DepartmentDto(Long id, String title, boolean isActive, String password) {
        this.id = id;
        this.title = title;
        this.isActive = isActive;
        this.password = password;
    }
}
