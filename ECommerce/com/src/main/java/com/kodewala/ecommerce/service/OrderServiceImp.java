package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.globalException.InsufficientStockException;
import com.kodewala.ecommerce.globalException.InvalidOrderException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Constants.OrderStatus;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartService;
import com.kodewala.ecommerce.repository.CustomerService;
import com.kodewala.ecommerce.repository.OrderService;
import com.kodewala.ecommerce.repository.ProductService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class OrderServiceImp implements OrderService {

    private final List<Order> orders = new ArrayList<>();

    private final CartService cartService;
    private final ProductService productService;
    private final CustomerService customerService;

    public OrderServiceImp(CartService cartService, ProductService productService, CustomerService customerService) {
        this.cartService = cartService;
        this.productService = productService;
        this.customerService = customerService;
    }


    @Override
    public Order placeOrder(String cusId) {
        customerService.getCustomerById(cusId);

//        get all cart items
        List<CartItem> cartItems = cartService.getAllCartItems(cusId);

        if (cartItems.isEmpty()){
            throw new InvalidOrderException("Cannot place order. shopping cart is empty");
        }


//        calculate total amount of cart items
        double totalAmount = cartItems.stream().mapToDouble(item -> item.getTotalPrice()).sum();

//        for (CartItem item:cartItems){
//            totalAmount += item.getTotalPrice();
//        }

        // Validate stock for every product BEFORE deducting anything
        for (CartItem item:cartItems){
            Product product = productService.getProductById(item.getProductId());

            if (item.getQuantity() > product.getQuantity()){
                throw new InsufficientStockException("Insufficient stock for product: "+item.getProductName());
            }
        }

//        generate orderId
        String orderId = generateOrderId(cusId);

//        Create order
        Order order = new Order(orderId, cusId, cartItems, totalAmount, OrderStatus.PLACED, LocalDateTime.now());

//        Deduct inventory
        for (CartItem item:cartItems){
            Product prod = productService.getProductById(item.getProductId());

            int updateQuantity = prod.getQuantity() - item.getQuantity();

            prod.setQuantity(updateQuantity);
        }

//        add to the list
        orders.add(order);

//        clear cart after successfully order
        cartService.deleteCart(cusId);

        return order;
    }

    public String generateOrderId(String cusId){
        Customer cus = customerService.getCustomerById(cusId);

        long hashCode = cusId.hashCode() + cus.getCustomerName().hashCode() + cus.getEmail().hashCode();

        return "ORD-"+hashCode;
    }

    @Override
    public Order getOrderDetails(String orderId) {

        return orders.stream()
                .filter(od -> od.getOrderId().equals(orderId))
                .findFirst()
                .orElseThrow(()-> new InvalidOrderException("Order with ID : "+orderId+" Not found"));

//        for (Order order:orders){
//            if (order.getOrderId().equals(orderId)){
//                return order;
//            }
//        }
//        throw new InvalidOrderException("Order with ID : "+orderId+" Not found");
    }

    @Override
    public List<Order> getCustomerOrders(String cusId) {
        customerService.getCustomerById(cusId);

//        List<Order> cusOrder = new ArrayList<>();

        List<Order> cusOrder = orders.stream()
                .filter(c -> c.getCustomerId().equals(cusId))
                .collect(Collectors.toList());

//        for (Order order:orders){
//            if (order.getCustomerId().equals(cusId)){
//                cusOrder.add(order);
//            }
//        }

        if (cusOrder.isEmpty()) {
            System.out.println("No order history found for this customer.");
        }

        return cusOrder;
    }

    @Override
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    @Override
    public String cancelOrder(String orderId) {

        Order order = getOrderDetails(orderId);

        if (order.getOrderStatus() == OrderStatus.CANCELLED){
            throw new InvalidOrderException("Order is already cancelled");
        }

        if (order.getOrderStatus() == OrderStatus.SHIPPED ||
                order.getOrderStatus() == OrderStatus.DELIVERED){
            throw new InvalidOrderException("Cannot cancel an order that has been shipped or delivered");
        }

//        Restore product quantities after cancel
        for (CartItem item:order.getCartItemsList()){
            Product product = productService.getProductById(item.getProductId());

            int updateQuantity = product.getQuantity() + item.getQuantity();

            product.setQuantity(updateQuantity);
        }

        order.setOrderStatus(OrderStatus.CANCELLED);

        return "Order cancelled successfully";
    }
}
