package com.kodewala.ecommerce.globalException;

public class EmptyResourceException extends RuntimeException{
    public EmptyResourceException(String message){
        super(message);
    }
}
