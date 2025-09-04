package com.example.session10_data_binding.controller;

import com.example.session10_data_binding.model.entity.Customer;
import com.example.session10_data_binding.model.entity.ROLE;
import com.example.session10_data_binding.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @GetMapping
    public String customers(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customer/listCustomers";
    }
@GetMapping("/add")
    public String showAddCustomerForm(Model model) {
    model.addAttribute("customer", new Customer());
    return "customer/addCustomer";
    }
    @PostMapping("/add")
    public String addCustomer(@Valid @ModelAttribute ("customer")Customer customer, BindingResult bindingResult,
                              RedirectAttributes redirectAttributes,Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customer", customer);
            return "customer/addCustomer";
        }
        boolean rs = customerService.save(customer);
        if (rs) {
            redirectAttributes.addFlashAttribute("message", "Customer has been saved successfully");
        }else {
            redirectAttributes.addFlashAttribute("message", "Customer could not be saved");
        }
        return "redirect:/customers";
    }
    @GetMapping("/edit/{id}")
    public String showEditCustomerForm(@PathVariable("id") Long id, Model model) {
        Customer customer = customerService.findById(id);
        if (customer != null) {
            model.addAttribute("customer", customer);
            model.addAttribute("customerId", customer.getId());
            return "customer/editCustomer";
        }
        return "redirect:/customers";
    }
    @PostMapping("/edit/{id}")
    public String updateCustomer (@Valid @ModelAttribute("customer") Customer customer,BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes,@PathVariable Long id,Model model) {
        Customer oldCustomer = customerService.findById(id);
        if (oldCustomer != null) {
            if(customerService.checkUsernameExist(customer.getUsername()) && !customer.getUsername().equals(oldCustomer.getUsername())) {
                bindingResult.rejectValue("username", "error.username","username đã tồn tại");
            }
            if (customerService.checkEmailExist(customer.getEmail()) && !customer.getEmail().equals(oldCustomer.getEmail())) {
                bindingResult.rejectValue("email","error.email","email đã tồn tại");
            }
            if (customerService.checkPhoneExist(customer.getPhone()) && !customer.getPhone().equals(oldCustomer.getPhone())) {
                bindingResult.rejectValue("phone","error.phone","phone đã tồn tại");
            }

        if (bindingResult.hasErrors()) {
            model.addAttribute("customer", customer);
            return "customer/editCustomer";
        }
        boolean rs = customerService.update(customer,id);
        if (rs) {
            redirectAttributes.addFlashAttribute("message", "Customer has been updated successfully");
        }else {
            redirectAttributes.addFlashAttribute("message", "Customer could not be updated");
        }
    }else {
            redirectAttributes.addFlashAttribute("message", "Customer not found");
        }
        return "redirect:/customers";
    }
    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        String rs = customerService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", rs);
        return "redirect:/customers";
    }
}
