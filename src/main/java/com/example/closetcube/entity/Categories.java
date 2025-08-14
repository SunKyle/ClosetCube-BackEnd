package com.example.closetcube.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;



@Data
public class Categories implements Serializable {

    // 序列化版本ID，用于Java序列化
    private static final long serialVersionUID = 1L;

    // 分类ID，作为主键，采用自增策略
    @TableId(value = "category_id", type = IdType.AUTO)
    private Long categoryId;

    // 分类名称
    private String name;

    // 分类描述
    private String description;

    // 创建时间
    private LocalDateTime createdAt;

    // 更新时间
    private LocalDateTime updatedAt;
}
