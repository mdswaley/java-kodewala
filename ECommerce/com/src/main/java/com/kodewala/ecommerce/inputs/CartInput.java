package com.kodewala.ecommerce.inputs;

import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartService;
import com.kodewala.ecommerce.repository.ProductService;

import java.util.List;
import java.util.Scanner;

public class CartInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static void addProductToCart(String customerId,ProductService productService, CartService cartService) {
        System.out.println("\n========== ALL PRODUCTS ==========");

        List<Product> products = productService.getAllProducts();

        products.stream().forEach(p -> System.out.println(p));

        System.out.println("\n========== ADD TO CART ==========");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.println(cartService.addProductToCart(customerId, productId, quantity));
    }

    public static void viewCart(String customerId, CartService cartService) {

        System.out.println("\n========== SHOPPING CART ==========");

        Scanner sc = new Scanner(System.in);

        List<CartItem> cartItems = cartService.getAllCartItems(customerId);

        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

//        Add stream api for reading using forEach method
        cartItems.stream().forEach(item -> System.out.println(item));

        System.out.println("Total Amount: " + cartService.calculateTotalCartItem(customerId));

//       implement increase or decrease quantity
        System.out.println("\nDo you want to increase or decrease product quantity? (yes/no)");

        String choice = sc.next();

        if (!choice.equalsIgnoreCase("yes")) {
            return;
        }

        System.out.println("1. Increase");
        System.out.println("2. Decrease");
        System.out.println("3. Exit");

        int no = sc.nextInt();

        switch (no) {
            case 1:
                increaseQuantity(customerId, cartService);
                break;

            case 2:
                decreaseQuantity(customerId, cartService);
                break;

            case 3:
                return;

            default:
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
        }

    }

    private static void increaseQuantity(String cusId, CartService cartService) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product ID : ");
        String prodId = sc.next();

        String res = cartService.increaseQuantity(cusId, prodId);

        System.out.println(res);
    }

    private static void decreaseQuantity(String cusId, CartService cartService) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter product ID : ");
        String prodId = sc.next();

        String res = cartService.decreaseQuantity(cusId, prodId);

        System.out.println(res);
    }

    public static void removeProductFromCart(String customerId, CartService cartService) {

        System.out.print("Enter Product ID to remove: ");
        String productId = scanner.nextLine();

        System.out.println(cartService.removeProductFromCart(customerId, productId));
    }

}
