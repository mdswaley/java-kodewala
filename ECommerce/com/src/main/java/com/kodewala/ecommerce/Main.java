package com.kodewala.ecommerce;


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

    private final Scanner sc = new Scanner(System.in);

    private final ProductService productService;
    private final CustomerService customerService;
    private final CartService cartService;
    private final OrderService orderService;

    public Main() {
        productService = new ProductServiceImp();
        customerService = new CustomerServiceImp();
        cartService = new CartServiceImp(productService, customerService);
        orderService = new OrderServiceImp(cartService, productService, customerService);
    }

    public static void main(String[] args) {

    }
}