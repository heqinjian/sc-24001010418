package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.AuthService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="认证")
@RestController @RequestMapping("/auth") @RequiredArgsConstructor
public class AuthController {
    private final AuthService auth;
    @io.swagger.v3.oas.annotations.Operation(summary="注册用户")
    @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<?> register(@jakarta.validation.Valid @RequestBody(required=false) com.printhub.dto.RegisterDTO body) { return ApiResponse.ok("注册成功",auth.register(body)); }
    @io.swagger.v3.oas.annotations.Operation(summary="登录")
    @PostMapping("/login")
    public ApiResponse<?> login(@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("登录成功",auth.login(body==null?Map.of():body)); }
    @io.swagger.v3.oas.annotations.Operation(summary="查询当前用户",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @GetMapping("/me")
    public ApiResponse<?> me() { return ApiResponse.ok(auth.me()); }
}
