package com.printhub.service;
import java.util.Map;
public interface OrderService {
    Object create(Map<String,Object> body);
    Object mine();
    Object detail(String rawId);
    Object all();
    Object status(String rawId,Object value);
}
