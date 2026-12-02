package com.printhub.exception;
public class BizException extends RuntimeException {
    public final int status;
    public final String code;
    public BizException(int status,String code,String message) {
        super(message);
        this.status=status;
        this.code=code;
    }
    public static BizException invalid(String message) { return new BizException(400,"VALIDATION_ERROR",message); }
    public static BizException missing(String message) { return new BizException(404,"NOT_FOUND",message); }
}
