package com.kodewala.ecommerce.inputs;

import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CustomerService;
import com.kodewala.ecommerce.repository.OrderService;
import com.kodewala.ecommerce.repository.ProductService;

import java.util.List;
import java.util.Scanner;

public class ProductInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static void addProduct(ProductService productService){
        System.out.println("\n========== ADD PRODUCT ==========");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String productName = scanner.nextLine();

        System.out.print("Enter Category: ");
        String category = scanner.nextLine();

        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();

        Product product = new Product(productId, productName, category, price, quantity, brand);

        String message = productService.addProduct(product);

        System.out.println(message);
    }

    public static void viewProducts(ProductService productService){
        System.out.println("\n========== ALL PRODUCTS ==========");

        List<Product> products = productService.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        products.stream().forEach(product -> System.out.println(product));

//        for (Product product : products) {
//            System.out.println(product);
//        }
    }

    public static void searchProduct(ProductService productService) {

        System.out.println("\n========== SEARCH PRODUCT ==========");
        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Category");
        System.out.println("4. Search by Brand");
        System.out.println("5. Search by Price Range");

        System.out.print("Choose option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        List<Product> products;

        switch (choice) {

            case 1:
                System.out.print("Enter Product ID: ");
                String productId = scanner.nextLine();

                System.out.println(productService.getProductById(productId));
                return;

            case 2:
                System.out.print("Enter Product Name: ");
                String name = scanner.nextLine();

                products = productService.getProductsByName(name);
                break;

            case 3:
                System.out.print("Enter Category: ");
                String category = scanner.nextLine();

                products = productService.getProductsByCategory(category);
                break;

            case 4:
                System.out.print("Enter Brand: ");
                String brand = scanner.nextLine();

                products = productService.getProductsByBrand(brand);
                break;

            case 5:
                System.out.print("Enter Minimum Price: ");
                double minPrice = scanner.nextDouble();

                System.out.print("Enter Maximum Price: ");
                double maxPrice = scanner.nextDouble();
                scanner.nextLine();

                products = productService.getProductsByRange(minPrice, maxPrice);
                break;

            default:
                System.out.println("Invalid choice.");
                return;
        }

        if (products.isEmpty()) {
            System.out.println("No matching products found.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }

    public static void updateProduct(ProductService productService) {

        System.out.println("\n========== UPDATE PRODUCT ==========");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        Product product = productService.getProductById(productId);

        System.out.println("Product Found: " + product);

        System.out.println("\n1. Update Price");
        System.out.println("2. Update Quantity");

        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter New Price: ");
                double price = scanner.nextDouble();
                scanner.nextLine();

                if (price < 0) {
                    System.out.println("Price cannot be negative.");
                    return;
                }

                String priceMessage = productService.updateProductPrice(productId, price);

                System.out.println(priceMessage);
                break;

            case 2:
                System.out.print("Enter New Quantity: ");
                int quantity = scanner.nextInt();
                scanner.nextLine();

                if (quantity < 0) {
                    System.out.println("Quantity cannot be negative.");
                    return;
                }

                String quantityMessage = productService.updateProductQuantity(productId, quantity);

                System.out.println(quantityMessage);
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    public static void deleteProduct(ProductService productService) {

        System.out.println("\n========== DELETE PRODUCT ==========");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        Product product = productService.getProductById(productId);

        System.out.println("Product Found: " + product);

        System.out.print("Are you sure you want to delete? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            String res = productService.deleteProduct(productId);

            System.out.println(res);

        } else {
            System.out.println("Delete operation cancelled.");
        }
    }

    public static void viewCustomers(CustomerService customerService) {

        System.out.println("\n========== ALL CUSTOMERS ==========");

        List<Customer> customers = customerService.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    public static void viewAllOrders(OrderService orderService) {

        System.out.println("\n========== ALL ORDERS ==========");

        List<Order> orders = orderService.getAllOrders();

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
            System.out.println("--------------------------------");
        }
    }
}
