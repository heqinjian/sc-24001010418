package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.AuthService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/auth") @RequiredArgsConstructor
public class AuthController {
    private final AuthService auth;
    @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<?> register(@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("注册成功",auth.register(body==null?Map.of():body)); }
    @PostMapping("/login")
    public ApiResponse<?> login(@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("登录成功",auth.login(body==null?Map.of():body)); }
    @GetMapping("/me")
    public ApiResponse<?> me() { return ApiResponse.ok(auth.me()); }
}
