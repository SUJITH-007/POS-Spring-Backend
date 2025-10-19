package com.Sujith.service.impl;

import com.Sujith.model.Customer;
import com.Sujith.repository.CustomerRespository;
import com.Sujith.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRespository customerRespository;

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRespository.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) throws Exception {
        Customer customerToUpdate = customerRespository.findById(id).orElseThrow(
                ()-> new Exception("Customer not found...")
        );
        customer.setFullName(customer.getFullName());
        customer.setEmail(customer.getEmail());
        customer.setPhone(customer.getPhone());
        return customerRespository.save(customer);
    }

    @Override
    public void deleteCustomer(Long id) throws Exception {
        Customer customerToUpdate = customerRespository.findById(id).orElseThrow(
                ()-> new Exception("Customer not found...")
        );
        //#
        customerRespository.delete(customerToUpdate);
    }

    @Override
    public Customer getCustomer(Long id) throws Exception {
        return  customerRespository.findById(id).orElseThrow(
                ()-> new Exception("Customer not found...")
        );
    }

    @Override
    public List<Customer> getAllCustomers() throws Exception {
        return customerRespository.findAll();
    }

    @Override
    public List<Customer> serachCustomer(String keyword) throws Exception {
        return customerRespository.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword);
    }
}
