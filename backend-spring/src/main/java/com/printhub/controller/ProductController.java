package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequiredArgsConstructor
public class ProductController {
    private final CatalogService catalog;
    @GetMapping("/products")
    public ApiResponse<?> list(@RequestParam Map<String,String> query) { return ApiResponse.ok(catalog.list(query)); }
    @GetMapping("/products/{id}")
    public ApiResponse<?> detail(@PathVariable String id) { return ApiResponse.ok(catalog.detail(id)); }
    @GetMapping("/categories")
    public ApiResponse<?> categories() { return ApiResponse.ok(catalog.categories()); }
}
