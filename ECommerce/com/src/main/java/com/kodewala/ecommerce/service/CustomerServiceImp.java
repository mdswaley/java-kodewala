package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.globalException.CustomerNotFoundException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CustomerServiceImp implements CustomerService {

    private final Map<String, Customer> customers = new HashMap<>();

    @Override
    public String registerCustomer(Customer customer) {
        if (customers.containsKey(customer.getCustomerId())){
            throw new RuntimeException("Customer already present with ID : "+customer.getCustomerId());
        }

        customers.put(customer.getCustomerId(), customer);

        return "Customer registered successfully";
    }

    @Override
    public Customer getCustomerDetails(String cusId) {
        return getCustomerById(cusId);
    }

    @Override
    public Customer getCustomerById(String cusId) {
        if (!customers.containsKey(cusId)){
            throw new CustomerNotFoundException("Customer with ID : "+cusId+" Not present");
        }

        return customers.get(cusId);
    }

    @Override
    public String updateCustomerAddress(String cusId, String updatedAddress) {
        Customer c = getCustomerById(cusId);

        c.setAddress(updatedAddress);

        return "Customer address updated successfully";
    }

    @Override
    public List<Customer> getAllCustomers() {
//        List<Customer> customerList = new ArrayList<>();

        return customers.values()
                .stream()
                .collect(Collectors.toList());

//        for (Map.Entry<String, Customer> entry : customers.entrySet()) {
//            customerList.add(entry.getValue());
//        }
//
//        return customerList;
    }
}
