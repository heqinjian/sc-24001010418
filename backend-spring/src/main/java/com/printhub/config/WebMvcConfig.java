package com.printhub.config;
import com.printhub.interceptor.JwtInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    private final JwtInterceptor jwt;
    private final String origin;
    public WebMvcConfig(JwtInterceptor jwt,@Value("${FRONTEND_URL:http://localhost:5173}") String origin) {
        this.jwt=jwt;
        this.origin=origin;
    }
    @Override public void addInterceptors(InterceptorRegistry registry) { registry.addInterceptor(new com.printhub.interceptor.LoggingInterceptor()); registry.addInterceptor(jwt); }
    @Override public void configurePathMatch(PathMatchConfigurer config) { config.setUseTrailingSlashMatch(true); }
    @Override public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins(origin).allowedMethods("GET","POST","PUT","PATCH","DELETE","OPTIONS")
            .allowedHeaders("*").exposedHeaders("Authorization");
    }
}
