package com.printhub.service.impl;
import com.printhub.service.ProductWriteService;
import com.printhub.service.CatalogCache;
import com.printhub.exception.BizException;
import com.printhub.util.Inputs;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.math.*;
import java.util.*;
@Service @RequiredArgsConstructor @Transactional
public class ProductWriteServiceImpl implements ProductWriteService {
    private final JdbcTemplate db;
    private final CatalogCache cache;
    private Map<String,Object> row(long id) {
        var rows=db.queryForList("""
            SELECT id,name,category_id,price,stock,image_url,description,specifications,status,
            CAST(created_at AS CHAR) created_at,CAST(updated_at AS CHAR) updated_at FROM products WHERE id=? FOR UPDATE
            """,id);
        if(rows.isEmpty()) throw BizException.missing("商品不存在");
        return rows.get(0);
    }
    private BigDecimal number(Map<String,Object> fields,String key,String message,boolean integer) {
        if(fields.containsKey(key)) {
            Object value=fields.get(key);
            String raw=value==null?"0":value.toString().trim();
            if(value instanceof Boolean flag) raw=flag?"1":"0";
            try {
                BigDecimal n=new BigDecimal(raw.isEmpty()?"0":raw);
                if(n.signum()>=0 && n.compareTo(BigDecimal.valueOf(1000000))<=0 && (!integer || n.stripTrailingZeros().scale()<=0)) return n;
            } catch(NumberFormatException ignored) {}
        }
        throw BizException.invalid(message);
    }
    private String optional(Map<String,Object> fields,String key,String message) {
        Object value=fields.getOrDefault(key,"");
        if(value instanceof String s) return s;
        throw BizException.invalid(message);
    }
    public Object save(String rawId,Map<String,Object> body) {
        Long id=rawId==null?null:Inputs.positive(rawId,"商品 ID 不合法");
        Map<String,Object> fields=id==null?new HashMap<>():row(id);
        if(body!=null) body.forEach((k,v)->{ if(rawId==null || v!=null) fields.put(k,v); });
        if(!(fields.get("name") instanceof String name) || name.trim().length()<2 || name.trim().length()>80) throw BizException.invalid("商品名称需为 2-80 个字符");
        long category=Inputs.positive(fields.get("category_id"),"请选择有效分类");
        var price=number(fields,"price","价格需为 0 到 1,000,000 之间的数字",false).setScale(2,RoundingMode.HALF_UP);
        int stock=number(fields,"stock","库存需为 0 到 1,000,000 之间的整数",true).intValueExact();
        String image=optional(fields,"image_url","图片地址格式不正确");
        String description=optional(fields,"description","描述格式不正确");
        String specs=optional(fields,"specifications","规格格式不正确");
        if(id==null) {
            if(db.queryForObject("SELECT COUNT(*) FROM categories WHERE id=?",Long.class,category)==0) throw BizException.invalid("分类不存在");
            db.update("INSERT INTO products(name,category_id,price,stock,image_url,description,specifications) VALUES (?,?,?,?,?,?,?)",
                name.trim(),category,price,stock,image,description,specs);
            id=db.queryForObject("SELECT LAST_INSERT_ID()",Long.class);
        } else {
            db.update("UPDATE products SET name=?, category_id=?, price=?, stock=?, image_url=?, description=?, specifications=?, updated_at=NOW() WHERE id=?",
                name.trim(),category,price,stock,image,description,specs,id);
        }
        cache.invalidate(id);
        return row(id);
    }
    public Object remove(String rawId) {
        long id=Inputs.positive(rawId,"商品 ID 不合法");
        row(id);
        db.update("UPDATE products SET status='off_shelf',updated_at=NOW() WHERE id=?",id);
        cache.invalidate(id);
        return Map.of("id",id);
    }
}
