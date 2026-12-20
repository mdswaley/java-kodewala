package com.kodewala.ecommerce;

import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CustomerService;
import com.kodewala.ecommerce.repository.ProductService;

public class DataInitializer {
    public static void loadSampleData(ProductService productService, CustomerService customerService){
        productService.addProduct(
                new Product("P101", "iPhone 16", "Mobile",
                        79999.00, 10, "Apple"));

        productService.addProduct(
                new Product("P102", "Samsung S25", "Mobile",
                        74999.00, 15, "Samsung"));

        productService.addProduct(
                new Product("P103", "MacBook Air M3", "Laptop",
                        114999.00, 5, "Apple"));

        productService.addProduct(
                new Product("P104", "Dell Inspiron 15", "Laptop",
                        58999.00, 8, "Dell"));

        productService.addProduct(
                new Product("P105", "Sony WH-1000XM5", "Headphones",
                        29999.00, 20, "Sony"));

        productService.addProduct(
                new Product("P106", "OnePlus Buds 3", "Earbuds",
                        5499.00, 25, "OnePlus"));

        productService.addProduct(
                new Product("P107", "LG 55-inch OLED TV", "Television",
                        129999.00, 4, "LG"));

        productService.addProduct(
                new Product("P108", "Logitech MX Master 3S", "Accessories",
                        8999.00, 12, "Logitech"));

        customerService.registerCustomer(
                new Customer("C101", "Rahul Sharma",
                        "rahul@gmail.com", "9876543210",
                        "Bangalore"));

        customerService.registerCustomer(
                new Customer("C102", "Priya Verma",
                        "priya@gmail.com", "9876543211",
                        "Hyderabad"));

        customerService.registerCustomer(
                new Customer("C103", "Amit Kumar",
                        "amit@gmail.com", "9876543212",
                        "Chennai"));

        customerService.registerCustomer(
                new Customer("C104", "Sneha Das",
                        "sneha@gmail.com", "9876543213",
                        "Bhubaneswar"));

        System.out.println("Sample data loaded successfully!");
    }
}
