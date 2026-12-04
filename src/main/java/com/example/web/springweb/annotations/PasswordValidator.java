package com.example.web.springweb.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<PasswordValidation, String> {
    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if (password == null) return true;
        if (!password.matches(".*[A-Z].*"))
            return buildViolation(context, "Password must contain an Upper case letter.");
        if (!password.matches(".*([a-z]).*"))
            return buildViolation(context, "Password must contain a Lower case letter.");
        if (!password.matches(".*[^a-zA-Z0-9].*"))
            return buildViolation(context, "Password must contain a special character.");
        if (password.length() < 10)
            return buildViolation(context, "Password must be at-least 10 characters.");
        return true;
    }

    private boolean buildViolation(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
        return false;
    }
}
