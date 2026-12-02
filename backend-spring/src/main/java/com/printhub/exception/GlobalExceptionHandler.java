package com.printhub.exception;
import com.printhub.common.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(BizException.class)
    ResponseEntity<?> business(BizException e) {
        return ResponseEntity.status(e.status).body(ApiResponse.fail(e.code,e.getMessage()));
    }
    @ExceptionHandler({NoHandlerFoundException.class,HttpRequestMethodNotSupportedException.class})
    ResponseEntity<?> missing(HttpServletRequest req) {
        return business(BizException.missing("Not found: "+req.getMethod()+" "+req.getRequestURI()));
    }
    @ExceptionHandler(Exception.class)
    ResponseEntity<?> unexpected(Exception e) {
        log.error("系统异常",e);
        return ResponseEntity.internalServerError().body(ApiResponse.fail("INTERNAL_ERROR","Internal server error"));
    }
}
