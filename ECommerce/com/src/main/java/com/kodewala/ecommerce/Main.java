package com.kodewala.ecommerce;


import com.kodewala.ecommerce.inputs.ProductInput;
import com.kodewala.ecommerce.repository.CartService;
import com.kodewala.ecommerce.repository.CustomerService;
import com.kodewala.ecommerce.repository.OrderService;
import com.kodewala.ecommerce.repository.ProductService;
import com.kodewala.ecommerce.service.CartServiceImp;
import com.kodewala.ecommerce.service.CustomerServiceImp;
import com.kodewala.ecommerce.service.OrderServiceImp;
import com.kodewala.ecommerce.service.ProductServiceImp;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private final ProductService productService;
    private final CustomerService customerService;
    private final CartService cartService;
    private final OrderService orderService;

    public Main() {
        productService = new ProductServiceImp();
        customerService = new CustomerServiceImp();
        cartService = new CartServiceImp(productService, customerService);
        orderService = new OrderServiceImp(cartService, productService, customerService);

//        adding some sample data
        DataInitializer.loadSampleData(productService, customerService);
    }

    public static void main(String[] args) {
        Main application = new Main();

        application.startApplication();
    }

    public void startApplication(){
        //        Start application
        boolean running = true;

        while (running) {
            System.out.println("\n========== E-COMMERCE APPLICATION ==========");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    adminMenu();
                    break;

                case 2:
                    customerMenu();
                    break;

                case 3:
                    System.out.println("Thank you. visit again!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();

    }

    public void adminMenu(){
        boolean running = true;

        while (running){
            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. View Customers");
            System.out.println("7. View All Orders");
            System.out.println("8. Exit");

            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Add Product");
                    ProductInput.addProduct(productService);
            }
        }
    }

    public void customerMenu(){

    }
}