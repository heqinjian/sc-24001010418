package com.printhub.service;
import java.util.Map;
public interface AuthService {
    Object register(com.printhub.dto.RegisterDTO body);
    Object login(Map<String,Object> body);
    Object me();
    void initializeAdmin(String username,String password);
}
