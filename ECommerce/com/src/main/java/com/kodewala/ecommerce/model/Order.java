package com.kodewala.ecommerce.model;

import com.kodewala.ecommerce.model.Enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private String orderId;
    private String customerId;
    private List<CartItems> cartItemsList;
    private double totalAmount;
    private OrderStatus orderStatus;
    private LocalDate localDate;
}
