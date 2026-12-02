package com.printhub.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.printhub.entity.Product;
import org.apache.ibatis.annotations.*;
import java.util.*;
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    String FIELDS="p.id,p.name,p.category_id,c.name AS category_name,p.price,p.stock,p.image_url,p.description,p.specifications";
    @Select("""
        <script>
        SELECT p.id,p.name,p.category_id,c.name AS category_name,p.price,p.stock,p.image_url,p.description,p.specifications
         FROM products p JOIN categories c ON c.id=p.category_id
         WHERE p.status='on_sale'
         <if test="keyword != ''">AND (p.name LIKE CONCAT('%',#{keyword},'%') OR p.description LIKE CONCAT('%',#{keyword},'%'))</if>
         <if test="category != null">AND p.category_id=#{category}</if>
         <choose>
           <when test="sort == 'asc'">ORDER BY p.price ASC,p.id</when>
           <when test="sort == 'desc'">ORDER BY p.price DESC,p.id</when>
           <otherwise>ORDER BY p.id</otherwise>
         </choose>
        </script>
        """)
    Page<Map<String,Object>> catalog(Page<?> page,String keyword,Long category,String sort);
    @Select("SELECT "+FIELDS+",p.status FROM products p JOIN categories c ON c.id=p.category_id WHERE p.id=#{id}")
    Map<String,Object> detail(long id);
    @Select("""
        SELECT c.id,c.name,c.description,COUNT(p.id) AS product_count
        FROM categories c LEFT JOIN products p ON p.category_id=c.id AND p.status='on_sale'
        GROUP BY c.id ORDER BY c.id
        """)
    List<Map<String,Object>> categories();
}
