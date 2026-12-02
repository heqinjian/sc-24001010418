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
    @io.swagger.v3.oas.annotations.Operation(summary="查询全部订单",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @GetMapping("/admin/orders")
    public ApiResponse<?> all() { return ApiResponse.ok(orders.all()); }
    @io.swagger.v3.oas.annotations.Operation(summary="更新订单状态",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @PatchMapping("/admin/orders/{id}/status")
    public ApiResponse<?> status(@PathVariable String id,@RequestBody(required=false) Map<String,Object> body) {
        return ApiResponse.ok("订单状态已更新",orders.status(id,body==null?null:body.get("status")));
    }
}
