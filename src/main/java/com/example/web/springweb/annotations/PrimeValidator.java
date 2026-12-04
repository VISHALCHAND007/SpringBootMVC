package com.example.web.springweb.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class PrimeValidator implements ConstraintValidator<PrimeValidation, Integer> {

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        return isPrime(value);
    }

    private boolean isPrime(Integer value) {
        for(int i = 2; i * i <= value; i++) {
            if(value % i == 0) return false;
        }
        return true;
    }
}
