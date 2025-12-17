package com.example.secutiry.Api;

public class ApiException extends RuntimeException{
    public ApiException(String message){
        super(message);
    }
}