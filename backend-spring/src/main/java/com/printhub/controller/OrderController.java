package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.OrderService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="订单")
@RestController @RequiredArgsConstructor
public class OrderController {
    private final OrderService orders;
    @io.swagger.v3.oas.annotations.Operation(summary="提交订单",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @PostMapping("/orders") @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<?> create(@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("下单成功",orders.create(body==null?Map.of():body)); }
    @io.swagger.v3.oas.annotations.Operation(summary="查询我的订单",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @GetMapping("/orders")
    public ApiResponse<?> mine() { return ApiResponse.ok(orders.mine()); }
    @io.swagger.v3.oas.annotations.Operation(summary="查询订单详情",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @GetMapping("/orders/{id}")
    public ApiResponse<?> detail(@PathVariable String id) { return ApiResponse.ok(orders.detail(id)); }
}
