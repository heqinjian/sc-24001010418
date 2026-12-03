package com.printhub.service;
import com.printhub.common.PageResult;
import java.util.Map;
public interface CatalogService {
    PageResult<?> list(Map<String,String> query);
    Object detail(String rawId);
    Object categories();
}
