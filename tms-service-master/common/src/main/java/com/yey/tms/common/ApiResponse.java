package com.yey.tms.common;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author yey
 * @since 2026-03-02
 */
public class ApiResponse<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260302L;

    public static final int SUCCESS = 0;
    public static final int ERROR = 1;

    private final int code;
    private final String message;
    private final T data;

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(SUCCESS, "success", data);
    }

    public static <T> ApiResponse<T> ok() {
        return new ApiResponse<>(SUCCESS, "success", null);
    }

    public static <T> ApiResponse<T> failure(String message) {
        return new ApiResponse<>(ERROR, message, null);
    }

    private ApiResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getMsg() {
        return message;
    }

    public T getData() {
        return data;
    }
}
