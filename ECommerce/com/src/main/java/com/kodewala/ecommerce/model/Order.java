package com.kodewala.ecommerce.model;

import com.kodewala.ecommerce.model.Constants.OrderStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private String customerId;
    private List<CartItem> cartItemsList;
    private double totalAmount;
    private OrderStatus orderStatus;
    private LocalDateTime orderDate;

    public Order(String orderId, String customerId, List<CartItem> cartItemsList, double totalAmount, OrderStatus orderStatus, LocalDateTime orderDate) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.cartItemsList = new ArrayList<>();

//        why do we copy the cartItem list
        for (CartItem item:cartItemsList){
            CartItem copy = new CartItem(item.getProductId(),
                    item.getProductName(),
                    item.getPrice(),
                    item.getQuantity());

            this.cartItemsList.add(copy);
        }

        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.orderDate = orderDate;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<CartItem> getCartItemsList() {
        return new ArrayList<>(cartItemsList);
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", cartItems=" + cartItemsList +
                ", totalAmount=" + totalAmount +
                ", orderStatus=" + orderStatus +
                ", orderDate=" + orderDate +
                '}';
    }
}
