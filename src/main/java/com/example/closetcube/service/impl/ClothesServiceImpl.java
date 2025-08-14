package com.example.closetcube.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.closetcube.entity.Clothes;
import com.example.closetcube.mapper.ClothesMapper;
import com.example.closetcube.service.IClothesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author Kyle
 * @since 2025-08-12
 */
@Service
public class ClothesServiceImpl extends ServiceImpl<ClothesMapper, Clothes> implements IClothesService {

    @Autowired
    ClothesMapper clothesMapper;

    /**
     * 根据分类 ID 获取衣服
     *
     * @param categoryId
     * @return
     */
    @Override
    public List<Clothes> getClothesByCategoryId(Long categoryId) {
        QueryWrapper<Clothes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("category_id",categoryId);
        List<Clothes> clothes = clothesMapper.selectList(queryWrapper);
        return clothes;
    }
}
