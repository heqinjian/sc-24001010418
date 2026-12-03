package com.printhub.service;
import java.util.Map;
public interface ProductWriteService {
    Object save(String rawId,Map<String,Object> body);
    Object remove(String rawId);
}
