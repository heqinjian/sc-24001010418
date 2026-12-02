package com.printhub.interceptor;
import jakarta.servlet.http.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.HandlerInterceptor;
@Slf4j
public class LoggingInterceptor implements HandlerInterceptor {
    @Override public boolean preHandle(HttpServletRequest req,HttpServletResponse res,Object handler) {
        req.setAttribute("startNanos",System.nanoTime());
        log.info("请求开始 {} {}",req.getMethod(),req.getRequestURI());
        return true;
    }
    @Override public void afterCompletion(HttpServletRequest req,HttpServletResponse res,Object handler,Exception ex) {
        long elapsed=(System.nanoTime()-(long)req.getAttribute("startNanos"))/1_000_000;
        log.info("请求结束 {} {} status={} 耗时={}ms userId={}",req.getMethod(),req.getRequestURI(),res.getStatus(),elapsed,req.getAttribute("userId"));
    }
}
