package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@io.swagger.v3.oas.annotations.tags.Tag(name="商品查询")
@RestController @RequiredArgsConstructor
public class ProductController {
    private final CatalogService catalog;
    @io.swagger.v3.oas.annotations.Operation(summary="查询商品列表")
    @GetMapping("/products")
    public ApiResponse<?> list(@RequestParam Map<String,String> query) { return ApiResponse.ok(catalog.list(query)); }
    @io.swagger.v3.oas.annotations.Operation(summary="查询商品详情")
    @GetMapping("/products/{id}")
    public ApiResponse<?> detail(@PathVariable String id) { return ApiResponse.ok(catalog.detail(id)); }
    @io.swagger.v3.oas.annotations.Operation(summary="查询分类和在售数量")
    @GetMapping("/categories")
    public ApiResponse<?> categories() { return ApiResponse.ok(catalog.categories()); }
}
