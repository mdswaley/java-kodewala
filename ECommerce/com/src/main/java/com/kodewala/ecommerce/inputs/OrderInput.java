package com.kodewala.ecommerce.inputs;

import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.repository.OrderService;

import java.util.List;
import java.util.Scanner;

public class OrderInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static void placeOrder(String customerId, OrderService orderService) {

        System.out.println("\n========== PLACE ORDER ==========");

        Order order = orderService.placeOrder(customerId);

        System.out.println("Order placed successfully!");
        System.out.println(order);
    }

    public static void viewOrderHistory(String customerId, OrderService orderService) {

        System.out.println("\n========== ORDER HISTORY ==========");

        List<Order> orders = orderService.getCustomerOrders(customerId);

        if (orders.isEmpty()) {
            System.out.println("No order history found.");
            return;
        }

        for (Order order : orders) {
            System.out.println("Order ID     : " + order.getOrderId());
            System.out.println("Order Date   : " + order.getOrderDate());
            System.out.println("Order Amount : " + order.getTotalAmount());
            System.out.println("Order Status : " + order.getOrderStatus());
            System.out.println("--------------------------------");
        }
    }

    public static void cancelOrder(OrderService orderService) {

        System.out.println("\n========== CANCEL ORDER ==========");

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        System.out.println(orderService.cancelOrder(orderId));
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
