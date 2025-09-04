package com.example.session10_data_binding.validator;

import com.example.session10_data_binding.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
@Component
public class UniquePhoneValidator implements ConstraintValidator<UniquePhone, String> {
    @Autowired
    private CustomerService customerService;

    @Override
    public boolean isValid(String phone, ConstraintValidatorContext context) {
        return phone != null && !customerService.checkPhoneExist(phone);
    }
}
