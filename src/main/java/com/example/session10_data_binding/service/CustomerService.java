package com.example.session10_data_binding.service;

import com.example.session10_data_binding.model.entity.Customer;
import com.example.session10_data_binding.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;


    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id);
    }

    public boolean save(Customer customer) {
        return customerRepository.save(customer) ;
    }

    public boolean update(Customer customer, Long id) {
        Customer oldCustomer = customerRepository.findById(id) ;
        if(oldCustomer == null){
            return false;
        }else {
            return customerRepository.save(customer);
        }
    }

    public String deleteById(Long id) {
        Customer customer = findById(id) ;
        if(customer != null){
            if (customer.getRole().toString().equals("ADMIN")) {
                return "Không thể xóa admin !";
            }else {
                customerRepository.delete(customer);
                return "Xóa thành công khách hàng !";
            }
        }else {
            return "Khách hàng không tồn tại !";
        }
    }

    public boolean checkEmailExist(String email) {
        return customerRepository.checkEmailExisted(email) ;
    }

    public boolean checkUsernameExist(String username) {
        return customerRepository.checkUsernameExisted(username) ;
    }

    public boolean checkPhoneExist(String phone) {
        return customerRepository.checkPhoneExisted(phone) ;
    }
}
