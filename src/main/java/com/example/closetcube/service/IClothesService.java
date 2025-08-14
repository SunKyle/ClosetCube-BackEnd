package com.example.closetcube.service;

import com.example.closetcube.entity.Clothes;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Kyle
 * @since 2025-08-12
 */
public interface IClothesService extends IService<Clothes> {
    /**
     * 根据分类 ID 获取衣服
     * @param categoryId
     * @return
     */
    List<Clothes> getClothesByCategoryId(Long categoryId);
}
