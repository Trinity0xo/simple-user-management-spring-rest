package com.example.usermanagement.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestApiResponse<T> {
    private boolean success;
    private String message;
    private Object error;
    private T data;
}