package com.example.closetcube;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.util.Collections;

public class CodeGenerator {

    public static void main(String[] args) {
        FastAutoGenerator.create(
                        "jdbc:mysql://localhost:3306/closetcube?useSSL=false&serverTimezone=Asia/Shanghai",
                        "root",
                        "sxk1997sxk"
                )
                .globalConfig(builder -> {
                    builder.author("Kyle")  // 作者
                            .outputDir(System.getProperty("user.dir") + "/src/main/java")  // 生成路径
                            .commentDate("yyyy-MM-dd")
                            .disableOpenDir();  // 生成后不自动打开文件夹
                })
                .packageConfig(builder -> {
                    builder.parent("com.example")  // 包名
                            .moduleName("closetcube")  // 子模块名
                            .pathInfo(Collections.singletonMap(OutputFile.xml,
                                    System.getProperty("user.dir") + "/src/main/resources/mapper"));  // mapper xml 生成路径
                })
                .strategyConfig(builder -> {
                    builder.addInclude("users", "clothes", "tags", "clothes_tags", "photos", "categories") // 需要生成的表
                            .addTablePrefix()  // 如果有表前缀写这里，比如"t_"
                            .entityBuilder()
                            .enableLombok()  // 实体支持 Lombok
                            .logicDeleteColumnName("deleted")  // 如果有逻辑删除字段，写这里
                            .mapperBuilder()
                            .enableMapperAnnotation() // 给 Mapper 接口加 @Mapper
                            .controllerBuilder()
                            .enableRestStyle()  // 生成 @RestController
                            .enableHyphenStyle();  // 请求路径驼峰转连字符
                })
                .templateEngine(new FreemarkerTemplateEngine())  // 模板引擎
                .execute();
    }
}
