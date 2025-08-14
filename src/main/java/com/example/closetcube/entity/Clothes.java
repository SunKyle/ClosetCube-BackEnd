package com.example.closetcube.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author Kyle
 * @since 2025-08-12
 */
@Getter
@Setter
public class Clothes implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "clothes_id", type = IdType.AUTO)
    private Long clothesId;

    private Long userId;

    private Long categoryId;

    private String name;

    private String brand;

    private BigDecimal price;

    private String size;

    private LocalDate purchaseDate;

    private Integer wearCount;

    private String status;

    private String notes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
