package com.printhub.entity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
@Data @TableName("products")
public class Product {
    @TableId private Long id;
    private String name;
    private Long categoryId;
    private BigDecimal price;
    private Integer stock;
    private String imageUrl;
    private String description;
    private String specifications;
    private String status;
}
