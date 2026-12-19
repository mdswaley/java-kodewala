package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.Product;

import java.util.List;

public interface ProductRepository {
//    add product
    String addProduct(Product product);

//    get all products
    List<Product> getAllProducts();

//    get product by id
    Product getProductById(String prodId);

//    get product by name
    List<Product> getProductsByName(String prodName);

//    get product by category
    List<Product> getProductsByCategory(String prodCategory);

//    update product price thorough product id and updated price
    String updateProductPrice(String prodId, Double updatedPrice);

//    update product quantity thorough product id and updated quantity
    String updateProductQuantity(String prodId, Integer updatedQuantity);

//    delete product thorough product id
    String deleteProduct(String prodId);
}
