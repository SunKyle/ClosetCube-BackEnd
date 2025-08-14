package com.example.closetcube.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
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
public class Tags implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "tag_id", type = IdType.AUTO)
    private Long tagId;

    private String name;

    private String category;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
