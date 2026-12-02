package com.printhub.config;
import com.printhub.service.AuthService;
import org.springframework.boot.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
@Component @Order(2) @RequiredArgsConstructor
public class AdminInitializer implements ApplicationRunner {
    private final AuthService auth;
    public void run(ApplicationArguments args) { auth.initializeAdmin(System.getenv("ADMIN_USERNAME"),System.getenv("ADMIN_PASSWORD")); }
}
