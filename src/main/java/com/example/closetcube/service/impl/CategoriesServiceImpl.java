package com.example.closetcube.service.impl;

import com.example.closetcube.entity.Categories;
import com.example.closetcube.mapper.CategoriesMapper;
import com.example.closetcube.service.ICategoriesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Kyle
 * @since 2025-08-12
 */
@Service
public class CategoriesServiceImpl extends ServiceImpl<CategoriesMapper, Categories> implements ICategoriesService {
    @Autowired
    private CategoriesMapper categoriesMapper;



}
