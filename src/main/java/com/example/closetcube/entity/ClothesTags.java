package com.example.closetcube.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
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
@TableName("clothes_tags")
public class ClothesTags implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "clothes_id", type = IdType.AUTO)
    private Long clothesId;

    private Long tagId;

    private LocalDateTime createdAt;
}
