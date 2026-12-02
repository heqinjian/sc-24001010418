package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.ProductWriteService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/products") @RequiredArgsConstructor
public class ProductWriteController {
    private final ProductWriteService products;
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<?> create(@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("商品已创建",products.save(null,body)); }
    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable String id,@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("商品已更新",products.save(id,body)); }
    @DeleteMapping("/{id}")
    public ApiResponse<?> remove(@PathVariable String id) { return ApiResponse.ok("商品已下架",products.remove(id)); }
}
