package com.printhub.controller;
import com.printhub.common.ApiResponse;
import com.printhub.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@io.swagger.v3.oas.annotations.tags.Tag(name="分类")
@RestController @RequiredArgsConstructor
public class CategoryController {
    private final CatalogService catalog;
    @io.swagger.v3.oas.annotations.Operation(summary="查询分类和在售数量")
    @GetMapping("/categories")
    public ApiResponse<?> categories() { return ApiResponse.ok(catalog.categories()); }
}
