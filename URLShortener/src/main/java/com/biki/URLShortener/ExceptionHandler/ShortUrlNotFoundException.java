package com.biki.URLShortener.ExceptionHandler;

public class ShortUrlNotFoundException extends RuntimeException{
    public ShortUrlNotFoundException(String message){
        super(message);
    }
}
