package com.printhub.controller;
import com.printhub.common.ApiResponse;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
@io.swagger.v3.oas.annotations.tags.Tag(name="健康检查")
@RestController
public class HealthController {
    @io.swagger.v3.oas.annotations.Operation(summary="服务状态")
    @GetMapping("/health")
    public ApiResponse<?> health() {
        return ApiResponse.ok(Map.of("service","printhub-backend","status","ok"));
    }
}
