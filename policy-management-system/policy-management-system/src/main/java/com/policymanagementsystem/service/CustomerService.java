package com.policymanagementsystem.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.policymanagementsystem.dao.CustomerDAO;
import com.policymanagementsystem.dto.CustomerDTO;
import com.policymanagementsystem.entity.Customer;

@Service
public class CustomerService {

    @Autowired
    private CustomerDAO customerDAO;

   
    public boolean registerCustomer(CustomerDTO dto) {

        
        Customer existingByEmail = customerDAO.findByEmail(dto.getEmail());
        if (existingByEmail != null) {
            return false;
        }
        Customer customer = new Customer();
        customer.setCustomerName(dto.getCustomerName());
        customer.setPassword(dto.getPassword());
        customer.setEmail(dto.getEmail());
        customer.setPhoneNumber(dto.getPhoneNumber());
        customer.setRegisteredDate(LocalDateTime.now());
        customerDAO.saveCustomer(customer);

        return true;
      
    }

   
    public Customer loginCustomer(String customerName, String password) {
        Customer customer = customerDAO.findByNameAndPassword(customerName, password);

        return customer;
    }
    
}
