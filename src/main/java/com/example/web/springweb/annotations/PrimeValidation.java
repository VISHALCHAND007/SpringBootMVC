package com.example.web.springweb.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Constraint(validatedBy = PrimeValidator.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface PrimeValidation {
    String message() default "Passed number is not prime.";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
