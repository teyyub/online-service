package com.market.online.dto;

import lombok.Data;

@Data
public class ResponseApi<T> {
    private String message;
    private T data;

    public ResponseApi(String message, T data) {
        this.message = message;
        this.data = data;
    }
}
