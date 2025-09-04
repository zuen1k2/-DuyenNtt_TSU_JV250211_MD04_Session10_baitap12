package com.example.session10_data_binding.validator;

import com.example.session10_data_binding.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
@Component
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {
    @Autowired
    private CustomerService customerService;

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        return email != null && !customerService.checkEmailExist(email);
    }
}
