package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.globalException.EmptyResourceException;
import com.kodewala.ecommerce.globalException.InsufficientStockException;
import com.kodewala.ecommerce.globalException.InvalidQuantityException;
import com.kodewala.ecommerce.globalException.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartService;
import com.kodewala.ecommerce.repository.CustomerService;
import com.kodewala.ecommerce.repository.ProductService;

import java.util.*;

public class CartServiceImp implements CartService {

    private final Map<String, List<CartItem>> customerCarts = new HashMap<>();
    private final ProductService productService;
    private final CustomerService customerService;

    public CartServiceImp(ProductService productService, CustomerService customerService) {
        this.productService = productService;
        this.customerService = customerService;
    }

    @Override
    public String addProductToCart(String cusId, String prodId, int quantity) {
        if (quantity <= 0) {
            throw new InvalidQuantityException("Quantity must be greater than zero");
        }

        Customer cus = customerService.getCustomerById(cusId);

        Product prod = productService.getProductById(prodId);

        List<CartItem> cart = customerCarts.get(cusId);

        if (cart == null || cart.isEmpty()){
            cart = new ArrayList<>();
            customerCarts.put(cusId, cart);
        }

//        check whether product already exists in cart
        CartItem existItem = cart.stream()
                .filter(item -> item.getProductId().equals(prodId))
                .findFirst().get();


//        for (CartItem item:cart){
//            if (item.getProductId().equals(prodId)){
//                existItem = item;
//                break;
//            }
//        }

        int requestQuantity = quantity;

//        storing requested quantity of product
        if (existItem != null){
            requestQuantity += existItem.getQuantity();
        }

//        if requested quantity is more than existing quantity throw exception
        if (requestQuantity > prod.getQuantity()){
            throw new InsufficientStockException("Available stock : "+prod.getQuantity());
        }

//        item already exist
//        if requested quantity is less than existing quantity. Set new quantity = req quantity + initial quantity
        if (existItem != null){
            existItem.setQuantity(requestQuantity);
        }  // if new item going to add
        else {
            CartItem cartItem = new CartItem(
                    prod.getProductId(),
                    prod.getProductName(),
                    prod.getPrice(),
                    quantity
            );

            cart.add(cartItem);
        }

        return "Product added to cart successfully";
    }

    @Override
    public String removeProductFromCart(String cusId, String prodId) {
        customerService.getCustomerById(cusId);

        List<CartItem> cart = customerCarts.get(cusId);

        if (cart == null || cart.isEmpty()){
            throw new EmptyResourceException("Shopping cart is empty");
        }

        Iterator<CartItem> itr = cart.iterator();

        while (itr.hasNext()){
            CartItem cartItem = itr.next();

            if (cartItem.getProductId().equals(prodId)){
                itr.remove();
                return "Product removed from cart successfully";
            }
        }

        throw new ProductNotFoundException("Product not found in cart");
    }

    @Override
    public String increaseQuantity(String cusId, String prodId) {

        customerService.getCustomerById(cusId);

        List<CartItem> cart = customerCarts.get(cusId);

        if (cart == null || cart.isEmpty()){
            throw new EmptyResourceException("Shopping cart is empty");
        }

        for (CartItem item:cart){

//            check product with id available or not
            if (item.getProductId().equals(prodId)) {
                Product prod = productService.getProductById(prodId);

//              increase qnt by 1
                int newQuantity = item.getQuantity() + 1;

//                check if cart qnt is greater than product qnt. Then throw exception
                if (newQuantity > prod.getQuantity()){
                    throw new InsufficientStockException("Insufficient stock");
                }

//                or else set the new qnt
                item.setQuantity(newQuantity);

                return "Quantity increased successfully";
            }
        }

        throw new ProductNotFoundException("Product not found in cart");
    }

    @Override
    public String decreaseQuantity(String cusId, String prodId) {

        customerService.getCustomerById(cusId);

        List<CartItem> cart = customerCarts.get(cusId);

        if (cart == null || cart.isEmpty()){
            throw new EmptyResourceException("Shopping cart is empty");
        }

//        Using iterator for iterating and removing
        Iterator<CartItem> itr = cart.iterator();

        while (itr.hasNext()){

            CartItem item = itr.next();

            if (item.getProductId().equals(prodId)){
                Product prod = productService.getProductById(prodId);

//                decrease qnt by 1
                int newQuantity = item.getQuantity() - 1;

//                if new quantity is less than 0 then remove
                if (newQuantity <= 0){
                    itr.remove();
                    return "Product removed from cart";
                }

//                or else set the new qnt
                item.setQuantity(newQuantity);

                return "Quantity decreased successfully";
            }
        }

        throw new ProductNotFoundException("Product not found in cart");
    }

    @Override
    public List<CartItem> getAllCartItems(String cusId) {

        customerService.getCustomerById(cusId);

        List<CartItem> cart = customerCarts.get(cusId);

        if (cart == null || cart.isEmpty()){
            throw new EmptyResourceException("Cart is Empty. Add some Items");
        }

        return new ArrayList<>(cart);
    }

    @Override
    public double calculateTotalCartItem(String cusId) {

        customerService.getCustomerById(cusId);

        List<CartItem> cart = customerCarts.get(cusId);

        if (cart == null || cart.isEmpty()){
            return 0;
        }

        double total = 0;

        for (CartItem item:cart){
            total += item.getTotalPrice();
        }

        return total;
    }

    @Override
    public String deleteCart(String cusId) {
        customerService.getCustomerById(cusId);

        customerCarts.remove(cusId);

        return "Shopping cart cleared successfully";
    }
}
