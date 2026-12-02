package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.OrderService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
public class OrderController {
    private final OrderService orders;
    @PostMapping("/orders") @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<?> create(@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("下单成功",orders.create(body==null?Map.of():body)); }
    @GetMapping("/orders")
    public ApiResponse<?> mine() { return ApiResponse.ok(orders.mine()); }
    @GetMapping("/orders/{id}")
    public ApiResponse<?> detail(@PathVariable String id) { return ApiResponse.ok(orders.detail(id)); }
    @GetMapping("/admin/orders")
    public ApiResponse<?> all() { return ApiResponse.ok(orders.all()); }
    @PatchMapping("/admin/orders/{id}/status")
    public ApiResponse<?> status(@PathVariable String id,@RequestBody(required=false) Map<String,Object> body) {
        return ApiResponse.ok("订单状态已更新",orders.status(id,body==null?null:body.get("status")));
    }
}
