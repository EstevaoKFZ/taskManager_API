package com.estevao.taskmaneger.util;

import java.time.LocalDateTime;

public class ApiResponse<T> {

    private LocalDateTime timestamp = LocalDateTime.now();
    private int status;
    private T data;

    public ApiResponse(int status, T data) {
        this.status = status;
        this.data = data;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public T getData() {
        return data;
    }
}
