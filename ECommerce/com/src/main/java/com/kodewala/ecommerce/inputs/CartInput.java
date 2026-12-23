package com.kodewala.ecommerce.inputs;

import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.repository.CartService;

import java.util.List;
import java.util.Scanner;

public class CartInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static void addProductToCart(String customerId, CartService cartService) {

        System.out.println("\n========== ADD TO CART ==========");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.println(cartService
                .addProductToCart(customerId, productId, quantity));
    }

    public static void viewCart(String customerId, CartService cartService) {

        System.out.println("\n========== SHOPPING CART ==========");

        Scanner sc = new Scanner(System.in);

        List<CartItem> cartItems = cartService.getAllCartItems(customerId);

        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        for (CartItem item : cartItems) {
            System.out.println(item);
        }

        System.out.println("Total Amount: " + cartService.calculateTotalCartItem(customerId));

//        need to implement increase or decrease quantity
        System.out.println("Increase or Decrease ? (inc / dec)");
        String inc = sc.next();
        if (inc.equalsIgnoreCase("inc")){
//            cartService.increaseQuantity(customerId, )
        }


    }

    public static void removeProductFromCart(String customerId, CartService cartService) {

        System.out.print("Enter Product ID to remove: ");
        String productId = scanner.nextLine();

        System.out.println(cartService.removeProductFromCart(customerId, productId));
    }

}
