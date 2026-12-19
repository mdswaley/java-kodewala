package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.CartItem;

import java.util.List;

public interface CartRepository {
//    add product to cart need customer id, product id and quantity
    String addProductToCart(String cusId, String prodId, int quantity);

//    remove product from cart
    String removeProductFromCart(String cusId, String prodId);

//    increase product quantity by 1
    String increaseProductQuantity(String cusId, String prodId);

//    decrease product quantity by 1
    String decreaseProductQuantity(String cusId, String prodId);

//    view all cart items
    List<CartItem> getAllCartItems();

//    calculate cart value
    double calculateTotalCartItem(String cusId);

//    clear the cart
    String deleteCart(String cusId);
}
