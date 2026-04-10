package com.ecommerce.validate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.aspectj.apache.bcel.ConstantsInitializer;

public class OrderStatusValidator implements ConstraintValidator<OrderStatusValidate,String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value.isEmpty()) {
            return false;
        }else {
            return true;
        }
    }
}
