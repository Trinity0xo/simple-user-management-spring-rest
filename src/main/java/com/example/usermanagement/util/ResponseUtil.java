package com.example.usermanagement.util;

import com.example.usermanagement.dto.response.RestApiResponse;

public class ResponseUtil {
    public static <T> RestApiResponse<T> success(T data, String message) {
        RestApiResponse<T> response = new RestApiResponse<>();
        response.setSuccess(true);
        response.setMessage(message);
        response.setData(data);
        return response;
    }

    public static <T> RestApiResponse<T> error(Object error, String message) {
        RestApiResponse<T> response = new RestApiResponse<>();
        response.setSuccess(false);
        response.setMessage(message);
        response.setError(error);
        return response;
    }
}
