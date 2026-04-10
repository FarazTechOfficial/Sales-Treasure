package com.ecommerce.exception;

public class BadApiException extends RuntimeException {

    public BadApiException(){
        super("Api not found !!");
    }
    public BadApiException(String message){
        super(message);
    }

}


