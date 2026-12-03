package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.OrderService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="后台订单")
@RestController @RequiredArgsConstructor
public class AdminOrderController {
    private final OrderService orders;
    @io.swagger.v3.oas.annotations.Operation(summary="查询全部订单",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @GetMapping("/admin/orders")
    public ApiResponse<?> all() { return ApiResponse.ok(orders.all()); }
    @io.swagger.v3.oas.annotations.Operation(summary="更新订单状态",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @PatchMapping("/admin/orders/{id}/status")
    public ApiResponse<?> status(@PathVariable String id,@RequestBody(required=false) Map<String,Object> body) {
        return ApiResponse.ok("订单状态已更新",orders.status(id,body==null?null:body.get("status")));
    }
}
