package com.printhub.common;
import com.fasterxml.jackson.annotation.JsonInclude;
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(boolean success, T data, String message, String code) {
    public static <T> ApiResponse<T> ok(T data) { return ok("ok", data); }
    public static <T> ApiResponse<T> ok(String message, T data) { return new ApiResponse<>(true,data,message,null); }
    public static ApiResponse<Void> fail(String code,String message) { return new ApiResponse<>(false,null,message,code); }
}
