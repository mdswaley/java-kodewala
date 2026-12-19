package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.Customer;

import java.util.List;

public interface CustomerRepository {

//    Register or signup customer
    String registerCustomer(Customer customer);

//    view customer details
    Customer getCustomerDetails(String cusId);

//    get customer by id
    Customer getCustomerById(String cusId);

//    update customer address
    String updateCustomerAddress(String cusId, String updatedAddress);

//    get all customers
    List<Customer> getAllCustomer();
}
