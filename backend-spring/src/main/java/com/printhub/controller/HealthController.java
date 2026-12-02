package com.printhub.controller;
import com.printhub.common.ApiResponse;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
@RestController
public class HealthController {
    @GetMapping("/health")
    public ApiResponse<?> health() {
        return ApiResponse.ok(Map.of("service","printhub-backend","status","ok"));
    }
}
