package com.manoj.website.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ProductPriceValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidProductPrice {

    String message() default "Product price must be between 0 and 1000000";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}