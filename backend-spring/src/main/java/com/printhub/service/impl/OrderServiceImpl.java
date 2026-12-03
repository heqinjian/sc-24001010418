package com.printhub.service.impl;
import com.printhub.service.OrderService;
import com.printhub.service.CatalogCache;
import com.printhub.context.UserContext;
import com.printhub.exception.BizException;
import com.printhub.util.Inputs;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.*;
import java.security.SecureRandom;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
@Service @RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final JdbcTemplate db;
    private final CatalogCache cache;
    private final SecureRandom random=new SecureRandom();
    private record Line(long id,String name,BigDecimal price,int stock,long quantity) {
        BigDecimal subtotal() { return price.multiply(BigDecimal.valueOf(quantity)).setScale(2,RoundingMode.HALF_UP); }
        BizException shortage() { return new BizException(409,"OUT_OF_STOCK","「"+name+"」库存不足（剩余 "+stock+"）"); }
    }
    private String text(Map<String,Object> body,String field) {
        return body.get(field) instanceof String s ? s.strip() : "";
    }
    @Transactional(rollbackFor=Exception.class)
    public Object create(Map<String,Object> body) {
        String recipient=text(body,"recipient"),phone=text(body,"phone"),address=text(body,"address");
        if(recipient.length()<2) throw BizException.invalid("请填写收货人姓名");
        if(!phone.matches("[0-9+\\-\\s]{7,20}")) throw BizException.invalid("请填写有效的联系电话");
        if(address.length()<5) throw BizException.invalid("请填写详细收货地址");
        if(!(body.get("items") instanceof List<?> items) || items.isEmpty()) throw BizException.invalid("订单中没有商品");
        var quantities=new LinkedHashMap<Long,Long>();
        for(Object item:items) {
            Map<?,?> fields=item instanceof Map<?,?> map?map:Map.of();
            long id=Inputs.positive(fields.get("productId"),"商品 ID 不合法");
            long qty=Inputs.positive(fields.get("quantity"),"购买数量必须为正整数");
            quantities.merge(id,qty,(a,b)->a>Long.MAX_VALUE-b?Long.MAX_VALUE:a+b);
        }
        var locked=new HashMap<Long,Line>();
        for(long id:new TreeSet<>(quantities.keySet())) {
            var rows=db.query("SELECT name,price,stock FROM products WHERE id=? AND status='on_sale' FOR UPDATE",
                (rs,n)->new Line(id,rs.getString(1),rs.getBigDecimal(2),rs.getInt(3),quantities.get(id)),id);
            if(!rows.isEmpty()) locked.put(id,rows.get(0));
        }
        BigDecimal total=BigDecimal.ZERO;
        for(long id:quantities.keySet()) {
            Line line=locked.get(id);
            if(line==null) throw BizException.missing("商品 "+id+" 不存在或已下架");
            if(line.stock()<line.quantity()) throw line.shortage();
            total=total.add(line.subtotal());
        }
        String number=insertOrder(recipient,phone,address,total);
        long orderId=db.queryForObject("SELECT LAST_INSERT_ID()",Long.class);
        for(long id:quantities.keySet()) {
            Line line=locked.get(id);
            db.update("INSERT INTO order_items(order_id,product_id,product_name,unit_price,quantity,subtotal) VALUES(?,?,?,?,?,?)",
                orderId,id,line.name(),line.price(),line.quantity(),line.subtotal());
            if(db.update("UPDATE products SET stock=stock-?,updated_at=NOW() WHERE id=? AND stock>=?",line.quantity(),id,line.quantity())!=1) throw line.shortage();
            cache.invalidate(id);
        }
        return Map.of("orderId",orderId,"orderNo",number,"totalAmount",total);
    }
    private String insertOrder(String recipient,String phone,String address,BigDecimal total) {
        String prefix="PH"+LocalDate.now(ZoneId.of("Asia/Shanghai")).format(DateTimeFormatter.BASIC_ISO_DATE);
        for(int attempt=1;;attempt++) {
            String number=prefix+String.format("%08X",random.nextInt());
            try {
                db.update("INSERT INTO orders(order_no,user_id,total_amount,recipient,phone,address) VALUES(?,?,?,?,?,?)",
                    number,UserContext.current().id(),total,recipient,phone,address);
                return number;
            } catch(DuplicateKeyException e) { if(attempt==3) throw e; }
        }
    }
    public Object mine() {
        return Map.of("items",db.queryForList("SELECT id,order_no,total_amount,status,recipient,CAST(created_at AS CHAR) created_at FROM orders WHERE user_id=? ORDER BY id DESC",UserContext.current().id()));
    }
    public Object detail(String rawId) {
        long id=Inputs.positive(rawId,"订单 ID 不合法");
        var rows=db.queryForList("SELECT id,order_no,user_id,total_amount,status,recipient,phone,address,CAST(created_at AS CHAR) created_at FROM orders WHERE id=? AND user_id=?",id,UserContext.current().id());
        if(rows.isEmpty()) throw BizException.missing("订单不存在");
        return Map.of("order",rows.get(0),"items",db.queryForList("SELECT id,product_id,product_name,unit_price,quantity,subtotal FROM order_items WHERE order_id=? ORDER BY id",id));
    }
    public Object all() {
        return Map.of("items",db.queryForList("""
            SELECT o.id,o.order_no,o.user_id,u.username,o.total_amount,o.status,o.recipient,o.phone,o.address,CAST(o.created_at AS CHAR) created_at,
                   (SELECT COUNT(*) FROM order_items i WHERE i.order_id=o.id) item_count
            FROM orders o JOIN users u ON u.id=o.user_id ORDER BY o.id DESC
            """));
    }
    @Transactional public Object status(String rawId,Object value) {
        long id=Inputs.positive(rawId,"订单 ID 不合法");
        if(!(value instanceof String status) || !List.of("pending","paid","shipped","completed","cancelled").contains(status))
            throw BizException.invalid("状态必须是：pending / paid / shipped / completed / cancelled");
        db.update("UPDATE orders SET status=? WHERE id=?",status,id);
        var rows=db.queryForList("SELECT id,order_no,status FROM orders WHERE id=?",id);
        if(rows.isEmpty()) throw BizException.missing("订单不存在");
        return rows.get(0);
    }
}
