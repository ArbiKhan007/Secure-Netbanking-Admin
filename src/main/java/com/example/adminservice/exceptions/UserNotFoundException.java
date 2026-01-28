package com.example.adminservice.exceptions;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String errorMessage){super(errorMessage);}
}
