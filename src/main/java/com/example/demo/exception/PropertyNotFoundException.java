package com.example.demo.exception;

public class PropertyNotFoundException extends RuntimeException {
    public PropertyNotFoundException(Long id) {
        super("Объект недвижимости не найден: " + id);
    }
}
