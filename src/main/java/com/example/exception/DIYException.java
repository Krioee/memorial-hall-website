package com.example.exception;

import lombok.Data;
@Data
public class DIYException extends RuntimeException{
    private String message;
    public DIYException(String message) {
        this.message = message;
    }
}
