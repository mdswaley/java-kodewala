package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.globalException.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductService;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImp implements ProductService {

    private final List<Product> products = new ArrayList<>();

    @Override
    public String addProduct(Product product) {

        for (Product product1:products){
            if (product1.getProductId().equals(product.getProductId())){
                throw new RuntimeException("Product with id : "+product.getProductId()+" already present");
            }
        }

        products.add(product);
        return "product added successfully";
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product getProductById(String prodId) {

        for (Product product1:products){
            if (product1.getProductId().equals(prodId)){
                return product1;
            }
        }

        throw new ProductNotFoundException("Product with ID : "+prodId+" not present");
    }

    @Override
    public List<Product> getProductsByName(String prodName) {
        List<Product> temp = new ArrayList<>();

        for (Product product1:products){
            if (product1.getProductName().equals(prodName)){
                temp.add(product1);
            }
        }

        return temp;
    }

    @Override
    public List<Product> getProductsByCategory(String prodCategory) {
        List<Product> temp = new ArrayList<>();

        for (Product product1:products){
            if (product1.getCategory().equals(prodCategory)){
                temp.add(product1);
            }
        }

        return temp;
    }

    @Override
    public List<Product> getProductsByBrand(String brand) {
        List<Product> temp = new ArrayList<>();

        for (Product p:products){
            if (p.getBrand().equals(brand)){
                temp.add(p);
            }
        }

        return temp;
    }

    @Override
    public List<Product> getProductsByRange(double minPrice, double maxPrice) {
        List<Product> temp = new ArrayList<>();

        for (Product p:products){
            if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice){
                temp.add(p);
            }
        }

        return temp;
    }


    @Override
    public String updateProductPrice(String prodId, double updatedPrice) {

        boolean isAvailable = false;

        for (Product product1:products){
            if (product1.getProductId().equals(prodId)){
                isAvailable = true;
                product1.setPrice(updatedPrice);
            }
        }

        if (isAvailable){
            return "Product price has been updated";
        }

        throw new ProductNotFoundException("Product with ID : "+prodId+" Not found");
    }

    @Override
    public String updateProductQuantity(String prodId, int updatedQuantity) {

        boolean isAvailable = false;

        for (Product product1:products){
            if (product1.getProductId().equals(prodId)){
                isAvailable = true;

                if (updatedQuantity < 0){
                    throw new RuntimeException("quantity should be valid");
                }
                product1.setQuantity(updatedQuantity);
            }
        }

        if (isAvailable){
            return "Product quantity has been updated";
        }

        throw new ProductNotFoundException("Product with ID : "+prodId+" Not found");
    }

    @Override
    public String deleteProduct(String prodId) {

        boolean isAvailable = false;

        for (Product product1:products){
            if (product1.getProductId().equals(prodId)){
                isAvailable = true;
                products.remove(product1);
            }
        }

        if (isAvailable){
            return "Product with ID : "+prodId+" has been deleted";
        }

        throw new ProductNotFoundException("Product with ID : "+prodId+" Not found");
    }
}
