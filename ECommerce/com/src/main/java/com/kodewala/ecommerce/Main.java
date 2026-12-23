package com.kodewala.ecommerce;


import com.kodewala.ecommerce.inputs.CartInput;
import com.kodewala.ecommerce.inputs.CustomerInput;
import com.kodewala.ecommerce.inputs.OrderInput;
import com.kodewala.ecommerce.inputs.ProductInput;
import com.kodewala.ecommerce.model.Customer;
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

    static{
        System.out.println("\n========== E-COMMERCE APPLICATION ==========");
    }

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

            try {
                switch (choice) {
                    case 1:
                        ProductInput.addProduct(productService);
                        break;

                    case 2:
                        ProductInput.viewProducts(productService);
                        break;

                    case 3:
                        ProductInput.searchProduct(productService);
                        break;

                    case 4:
                        ProductInput.updateProduct(productService);
                        break;

                    case 5:
                        ProductInput.deleteProduct(productService);
                        break;

                    case 6:
                        ProductInput.viewCustomers(customerService);
                        break;

                    case 7:
                        ProductInput.viewAllOrders(orderService);
                        break;

                    case 8:
                        running = false;
                        System.out.println("Exiting Admin Menu...");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again!");
                }

            } catch (RuntimeException e){
                System.out.println("Error: "+e.getMessage());
            }
        }
    }


    private void customerMenu() {

        boolean running = true;
        String customerId = null;

        while (running) {

            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Products");
            System.out.println("4. Search Product");
            System.out.println("5. Add Product to Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Remove Product from Cart");
            System.out.println("8. Place Order");
            System.out.println("9. View My Orders");
            System.out.println("10. Cancel Order");
            System.out.println("11. Logout");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        CustomerInput.registerCustomer(customerService);
                        break;

                    case 2:
                        System.out.print("Enter Customer ID: ");
                        String inputId = sc.nextLine();

                        Customer customer = customerService.getCustomerById(inputId);

                        if (customer != null) {
                            customerId = inputId;
                            System.out.println("Welcome, " + customer.getCustomerName() + "!");
                        }
                        break;

                    case 3:
                        ProductInput.viewProducts(productService);
                        break;

                    case 4:
                        ProductInput.searchProduct(productService);
                        break;

                    case 5:
                        if (customerId == null) {
                            System.out.println("Please login first.");
                            break;
                        }

                        CartInput.addProductToCart(customerId, productService, cartService);
                        break;

                    case 6:
                        if (customerId == null) {
                            System.out.println("Please login first.");
                            break;
                        }

                        CartInput.viewCart(customerId, cartService);
                        break;

                    case 7:
                        if (customerId == null) {
                            System.out.println("Please login first.");
                            break;
                        }

                        CartInput.removeProductFromCart(customerId, cartService);
                        break;

                    case 8:
                        if (customerId == null) {
                            System.out.println("Please login first.");
                            break;
                        }

                        OrderInput.placeOrder(customerId, orderService);
                        break;

                    case 9:
                        if (customerId == null) {
                            System.out.println("Please login first.");
                            break;
                        }

                        OrderInput.viewOrderHistory(customerId, orderService);
                        break;

                    case 10:
                        if (customerId == null) {
                            System.out.println("Please login first.");
                            break;
                        }

                        OrderInput.cancelOrder(orderService);
                        break;

                    case 11:
                        customerId = null;
                        running = false;

                        System.out.println("Logged out successfully.");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

}