package com.biki.URLShortener.ExceptionHandler;

public class LinkExpiredException extends RuntimeException{
    public LinkExpiredException(String message){
        super(message);
    }
}
