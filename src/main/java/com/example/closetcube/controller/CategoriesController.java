package com.example.closetcube.controller;

import com.example.closetcube.common.Result;
import com.example.closetcube.entity.Categories;
import com.example.closetcube.entity.Clothes;
import com.example.closetcube.enums.ErrorCode;
import com.example.closetcube.service.ICategoriesService;
import com.example.closetcube.service.IClothesService;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 衣物分类控制器
 *
 * @author Kyle
 * @since 2025-08-12
 */
@RestController
@RequestMapping("/api/v1/categories")
public class CategoriesController {
    @Autowired
    private ICategoriesService categoriesService;
    @Autowired
    private IClothesService clothesService;

    // 查询所有分类
    @GetMapping("")
    public List<Categories> getAllCategories() {
        return categoriesService.list();
    }

    // 添加分类
    @PostMapping("")
    public Result<Categories> addCategory(@RequestBody Categories category) {
        boolean saved = categoriesService.save(category);
        if (saved) {
            return Result.success();
        }
        return Result.failure(ErrorCode.ADD_CATEGORY_FAILED);
    }

    // 删除分类
    @DeleteMapping("/{id}")
    public Result<Categories> delCategory(@PathVariable Long id) {
        List<Clothes> clothes = clothesService.getClothesByCategoryId(id);
        if (!clothes.isEmpty()){
            return Result.failure(400, "分类下有衣物");
        }

        boolean del = categoriesService.removeById(id);
        if (del) {
            return Result.success();
        }
        return Result.failure(ErrorCode.DELETE_CATEGORY_FAILED);
    }

}
