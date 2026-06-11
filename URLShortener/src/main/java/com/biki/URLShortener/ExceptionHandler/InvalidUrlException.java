package com.biki.URLShortener.ExceptionHandler;

public class InvalidUrlException extends RuntimeException{
    public InvalidUrlException(String message){
        super(message);
    }
}
