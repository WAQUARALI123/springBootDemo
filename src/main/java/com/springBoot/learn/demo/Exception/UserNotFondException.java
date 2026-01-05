package com.springBoot.learn.demo.Exception;

public class UserNotFondException extends RuntimeException{

    public UserNotFondException(String message){
        super(message);
    }
}
