package com.example.closetcube.controller;

import com.example.closetcube.common.Result;
import com.example.closetcube.entity.Clothes;
import com.example.closetcube.service.IClothesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @author Kyle
 * @since 2025-08-12
 */
@RestController
@RequestMapping("/api/v1/clothes")
public class ClothesController {
    @Autowired
    IClothesService clothesService;

    /**
     * 根据分类查询衣物
     *
     * @param categoryId
     * @return
     */
    @GetMapping("/{categoryId}")
    public Result<List<Clothes>> getClothesByCategory(@PathVariable Long categoryId) {
        List<Clothes> clothesList = clothesService.getClothesByCategoryId(categoryId);
        return Result.success(clothesList);
    }

    /**
     * 新增衣物
     *
     * @param clothes
     * @return
     */
    @PostMapping("")
    public Result<Clothes> addClothes(@RequestBody Clothes clothes) {
        boolean save = clothesService.save(clothes);
        if (save) {
            return Result.success(clothes);
        }
        return Result.failure(400, "新增衣物失败");
    }

    /**
     * 删除衣物
     *
     * @param clothesId
     * @return
     */
    @DeleteMapping("/{clothesId}")
    public Result<String> deleteClothes(@PathVariable Long clothesId) {
        boolean remove = clothesService.removeById(clothesId);
        if (remove) {
            return Result.success("删除衣物成功");
        }
        return Result.failure(400, "删除衣物失败");
    }

    /**
     * 修改衣物信息
     *
     * @param clothesId
     * @param clothes
     *      * @return
     */
    @PutMapping("/{clothesId}")
    public Result<Clothes> updateClothes(@PathVariable Long clothesId, @RequestBody Clothes clothes) {
        clothes.setClothesId(clothesId);
        boolean update = clothesService.updateById(clothes);
        if (update) {
            return Result.success(clothes);
        }
        return Result.failure(400, "修改衣物信息失败");
    }

}
