package com.manoj.website.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ProductPriceValidator
        implements ConstraintValidator<ValidProductPrice, Double> {

    @Override
    public boolean isValid(
            Double price,
            ConstraintValidatorContext context) {

        if (price == null) {
            return true;
        }

        return price > 0 && price <= 1000000;
    }
}