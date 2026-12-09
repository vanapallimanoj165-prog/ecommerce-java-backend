package com.manoj.website.exception;

import java.time.LocalDateTime;

public class ErrorResponse {
    private LocalDateTime timestrap;
    private int status;
    private String message;
    public ErrorResponse(int status,String message){
        this.timestrap=LocalDateTime.now();
        this.status=status;
        this.message=message;
    }

    public LocalDateTime getTimestrap() {
        return timestrap;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
