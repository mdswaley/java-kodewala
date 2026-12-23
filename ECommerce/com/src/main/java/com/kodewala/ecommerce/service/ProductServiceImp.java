package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.globalException.InvalidQuantityException;
import com.kodewala.ecommerce.globalException.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductServiceImp implements ProductService {

    private final List<Product> products = new ArrayList<>();  // Try with HashSet. For reading purpose

    @Override
    public String addProduct(Product product) {

        boolean isPresent = products.stream()
                            .anyMatch(product1 -> product1.getProductId().equals(product.getProductId()));

//        found if any product with exist ID
        if (isPresent){
            throw new RuntimeException("Product with id : "+product.getProductId()+" already present");
        }

//        for (Product product1:products){
//            if (product1.getProductId().equals(product.getProductId())){
//                throw new RuntimeException("Product with id : "+product.getProductId()+" already present");
//            }
//        }

        products.add(product);
        return "product added successfully";
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product getProductById(String prodId) {

//        convert to stream
        return products.stream()
                .filter(pr1 -> pr1.getProductId().equals(prodId))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product with ID : "+prodId+" not present"));

//        for (Product product1:products){
//            if (product1.getProductId().equals(prodId)){
//                return product1;
//            }
//        }

//        throw new ProductNotFoundException("Product with ID : "+prodId+" not present");
    }

    @Override
    public List<Product> getProductsByName(String prodName) {

        return products.stream()
                .filter(product1 -> product1.getProductName().equals(prodName))
                .collect(Collectors.toList());

//        for (Product product1:products){
//            if (product1.getProductName().equals(prodName)){
//                temp.add(product1);
//            }
//        }

//        return temp;
    }

    @Override
    public List<Product> getProductsByCategory(String prodCategory) {

        return products.stream().filter(product1 -> product1.getCategory().equals(prodCategory))
                .collect(Collectors.toList());

//        for (Product product1:products){
//            if (product1.getCategory().equals(prodCategory)){
//                temp.add(product1);
//            }
//        }
//
//        return temp;
    }

    @Override
    public List<Product> getProductsByBrand(String brand) {

        return products.stream().filter(p -> p.getBrand().equals(brand))
                .collect(Collectors.toList());

//        for (Product p:products){
//            if (p.getBrand().equals(brand)){
//                temp.add(p);
//            }
//        }
//
//        return temp;
    }

    @Override
    public List<Product> getProductsByRange(double minPrice, double maxPrice) {

        return products.stream()
                .filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice)
                .collect(Collectors.toList());

//        for (Product p:products){
//            if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice){
//                temp.add(p);
//            }
//        }
//
//        return temp;
    }


    @Override
    public String updateProductPrice(String prodId, double updatedPrice) {

        if (updatedPrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        return products.stream()
                .filter(p -> p.getProductId().equals(prodId))
                .findFirst()
                .map(p -> {
                    p.setPrice(updatedPrice);
                    return "Product price has been updated.";
                })
                .orElseThrow(()->
                        new ProductNotFoundException("Product with ID : "+prodId+" Not found"));

//        for (Product product1:products){
//            if (product1.getProductId().equals(prodId)){
//                product1.setPrice(updatedPrice);
//                return "Product price has been updated.";
//            }
//        }
//
//        throw new ProductNotFoundException("Product with ID : "+prodId+" Not found");
    }

    @Override
    public String updateProductQuantity(String prodId, int updatedQuantity) {

        if (updatedQuantity < 0) {
            throw new InvalidQuantityException("Quantity cannot be negative.");
        }

        return products.stream()
                .filter(product1 -> product1.getProductId().equals(prodId))
                .findFirst()
                .map(p -> { // return  Optional<String>. Because findFirst() returns an Optional<Product>
                    p.setQuantity(updatedQuantity);
                    return "Product quantity has been updated";
                })
                .orElseThrow(
                        ()-> new ProductNotFoundException("Product with ID : "+prodId+" Not found"));


//        for (Product product1:products){
//            if (product1.getProductId().equals(prodId)){
//                product1.setQuantity(updatedQuantity);
//                return "Product quantity has been updated";
//            }
//        }
//
//        throw new ProductNotFoundException("Product with ID : "+prodId+" Not found");
    }

    @Override
    public String deleteProduct(String prodId) {

        return products.stream()
                .filter(product1 -> product1.getProductId().equals(prodId))
                .findFirst()
                .map(p -> {
                    products.remove(p);
                    return "Product with ID : "+prodId+" has been deleted";
                })
                .orElseThrow(() -> new ProductNotFoundException("Product with ID : "+prodId+" Not found"));

//        for (Product product1:products){
//            if (product1.getProductId().equals(prodId)){
//                products.remove(product1);
//                return "Product with ID : "+prodId+" has been deleted";
//            }
//        }
//
//        throw new ProductNotFoundException("Product with ID : "+prodId+" Not found");
    }
}
