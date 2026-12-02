package com.printhub.service;
import java.time.Duration;
import java.util.function.Supplier;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.*;
@Service @Slf4j
public class CatalogCache {
    private final RedisTemplate<String,Object> redis;
    public CatalogCache(@Qualifier("catalogRedis") RedisTemplate<String,Object> redis) { this.redis=redis; }
    public Object read(String key,Supplier<?> loader) {
        try {
            Object cached=redis.opsForValue().get(key);
            if (cached!=null) return cached;
        } catch(RuntimeException e) { log.warn("缓存读取失败 {}",key,e); }
        Object data=loader.get();
        try { redis.opsForValue().set(key,data,Duration.ofSeconds(120)); }
        catch(RuntimeException e) { log.warn("缓存写入失败 {}",key,e); }
        return data;
    }
    public void invalidate(long id) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override public void afterCommit() {
                try { redis.delete(java.util.List.of("product:detail:"+id,"category:all")); }
                catch(RuntimeException e) { log.warn("缓存删除失败 {}",id,e); }
            }
        });
    }
}
