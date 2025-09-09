package com.mrearsbig.api.helper;

import com.mrearsbig.api.dto.user.Response;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ResponseUtil {
    public static <T> Response<T> responseCreated(T data) {
        return Response.<T>builder()
                .code("AUT_201")
                .message("Successfully registered user")
                .data(data)
                .build();
    }

    public static <T> Response<T> responseSuccess(T data) {
        return Response.<T>builder()
                .code("AUT_200")
                .message("User found successfully")
                .data(data)
                .build();
    }
}
