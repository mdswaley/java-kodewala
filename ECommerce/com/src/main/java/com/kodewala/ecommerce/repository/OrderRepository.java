package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.Order;

import java.util.List;

public interface OrderRepository {
    Order placeOrder(String cusId);

    Order getOrderDetails(String orderId);

    List<Order> getCustomerOrders(String cusId);

    List<Order> getAllOrders();

    String cancelOrder(String orderId);
}
