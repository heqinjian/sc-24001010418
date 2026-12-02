package com.printhub.interceptor;
import com.printhub.context.UserContext;
import com.printhub.exception.BizException;
import com.printhub.util.JwtUtil;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
@Component @RequiredArgsConstructor
public class JwtInterceptor implements HandlerInterceptor {
    private final JwtUtil jwt;
    @Override public boolean preHandle(HttpServletRequest req,HttpServletResponse res,Object handler) {
        if (!(handler instanceof HandlerMethod method) || !method.getBeanType().getPackageName().equals("com.printhub.controller")) return true;
        String path=req.getRequestURI().substring(req.getContextPath().length());
        String verb=req.getMethod();
        if ((verb.equals("GET") || verb.equals("HEAD")) && path.matches("/(health|categories|products(/[^/]+)?)/?")) return true;
        if (verb.equals("POST") && path.matches("/auth/(login|register)/?")) return true;
        String header=req.getHeader("Authorization");
        String[] parts=header==null ? new String[0] : header.split(" ");
        if (parts.length<2 || !parts[0].equals("Bearer") || parts[1].isEmpty()) throw new BizException(401,"UNAUTHORIZED","请先登录");
        UserContext user;
        try { user=jwt.parse(parts[1]); }
        catch(RuntimeException e) { throw new BizException(401,"UNAUTHORIZED","登录已失效，请重新登录"); }
        if (path.startsWith("/admin/") || path.startsWith("/products")) user.requireAdmin();
        UserContext.set(user);
        req.setAttribute("userId",user.id());
        return true;
    }
    @Override public void afterCompletion(HttpServletRequest req,HttpServletResponse res,Object h,Exception ex) { UserContext.clear(); }
}
