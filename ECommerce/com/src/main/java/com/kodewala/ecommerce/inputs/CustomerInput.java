package com.kodewala.ecommerce.inputs;

import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerService;

import java.util.Scanner;

public class CustomerInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static void registerCustomer(CustomerService customerService) {

        System.out.println("\n========== CUSTOMER REGISTRATION ==========");

        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Mobile: ");
        String mobile = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        Customer customer = new Customer(customerId, name, email, mobile, address);

        customerService.registerCustomer(customer);

        System.out.println("Customer registered successfully.");
    }

}
