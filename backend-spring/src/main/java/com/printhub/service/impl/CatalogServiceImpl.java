package com.printhub.service.impl;
import com.printhub.service.CatalogService;
import com.printhub.service.CatalogCache;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.printhub.common.PageResult;
import com.printhub.mapper.ProductMapper;
import com.printhub.exception.BizException;
import com.printhub.util.Inputs;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
@Service @RequiredArgsConstructor
public class CatalogServiceImpl implements CatalogService {
    private final ProductMapper products;
    private final CatalogCache cache;
    public PageResult<?> list(Map<String,String> query) {
        long page=Inputs.page(query.getOrDefault("page",""),1);
        long size=Math.min(50,Inputs.page(query.getOrDefault("pageSize",""),12));
        String category=query.getOrDefault("categoryId","");
        var rows=products.catalog(new Page<>(page,size),query.getOrDefault("keyword","").trim(),
            category.isEmpty()?null:Inputs.positive(category,"categoryId 必须为正整数"),query.get("sort"));
        return new PageResult<>(rows.getRecords(),rows.getTotal(),page,size);
    }
    public Object detail(String rawId) {
        long id=Inputs.positive(rawId,"商品 ID 不合法");
        return cache.read("product:detail:"+id,()->{
            var row=products.detail(id);
            if(row==null) throw BizException.missing("商品不存在");
            return row;
        });
    }
    public Object categories() {
        return Map.of("items",cache.read("category:all",products::categories));
    }
}
