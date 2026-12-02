package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.ProductWriteService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="商品管理")
@RestController @RequestMapping("/products") @RequiredArgsConstructor
public class ProductWriteController {
    private final ProductWriteService products;
    @io.swagger.v3.oas.annotations.Operation(summary="创建商品",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<?> create(@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("商品已创建",products.save(null,body)); }
    @io.swagger.v3.oas.annotations.Operation(summary="更新商品",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable String id,@RequestBody(required=false) Map<String,Object> body) { return ApiResponse.ok("商品已更新",products.save(id,body)); }
    @io.swagger.v3.oas.annotations.Operation(summary="下架商品",security=@io.swagger.v3.oas.annotations.security.SecurityRequirement(name="Authorization"))
    @DeleteMapping("/{id}")
    public ApiResponse<?> remove(@PathVariable String id) { return ApiResponse.ok("商品已下架",products.remove(id)); }
}
