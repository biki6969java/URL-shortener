package com.biki.URLShortener.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ShortUrlNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ShortUrlNotFoundException ex){
        return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(LinkExpiredException.class)
    public ResponseEntity<String> handleExpired(LinkExpiredException ex){
        return ResponseEntity.status(410).body(ex.getMessage());
    }
    @ExceptionHandler(InvalidUrlException.class)
    public ResponseEntity<String> handleInvalidUrl(InvalidUrlException ex){
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
    @ExceptionHandler(ShortCodeAlreadyExistsException.class)
    public ResponseEntity<String> handleShortCodeExists(ShortCodeAlreadyExistsException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }

}
