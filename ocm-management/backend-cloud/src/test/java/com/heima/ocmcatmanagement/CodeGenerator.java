package com.heima.ocmcatmanagement;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.sql.Types;
import java.util.Collections;

public class CodeGenerator {
//    public static void main(String[] args) {
//        FastAutoGenerator.create("jdbc:mysql://localhost:3306/cat_catcher?useUnicode=true&characterEncoding=utf-8",
//                        "root", "root")
//                .globalConfig(builder -> {
//                    builder.author("computer114514") // 设置作者
//                            .outputDir("src\\main\\java"); // 输出目录
//                })
//                .packageConfig(builder -> {
//                    builder.parent("com.heima.ocmcatmanagement") // 设置父包名（你的项目包名）
//                            .moduleName("system") // 设置父包模块名（可选）
//                            .controller("controller")
//                            .entity("entity")
//                            .service("service")
//                            .serviceImpl("service.impl")
//                            .mapper("mapper")
//                            .xml("mapper.xml") // Mapper XML 文件输出目录
//                            .pathInfo(Collections.singletonMap(OutputFile.xml, "src/main/resources/mapper"));
//                })
//                .strategyConfig(builder -> {
//                    builder.addInclude("Admin") // 设置需要生成的表名，多个表用逗号分隔
//                            .addTablePrefix("sys_"); // 设置过滤表前缀（比如 sys_admin 生成为 Admin）
//                })
//                .templateEngine(new com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine()) // 使用默认模板引擎
//                .execute();
//    }
public static void main(String[] args) {
        FastAutoGenerator.create("jdbc:mysql://localhost:3306/cat_catcher?useUnicode=true&characterEncoding=utf-8",
                        "root", "root")
            .globalConfig(builder -> {
                builder.author("computer114514") // 设置作者
//                        .enableSwagger() // 开启 swagger 模式
                        .outputDir("C:\\Users\\30580\\Desktop\\项目\\电子猫猫后台管理\\OCM-CatManagement\\src\\main\\java"); // 指定输出目录
            })
            .dataSourceConfig(builder ->
                    builder.typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
                        int typeCode = metaInfo.getJdbcType().TYPE_CODE;
                        if (typeCode == Types.SMALLINT) {
                            // 自定义类型转换
                            return DbColumnType.INTEGER;
                        }
                        return typeRegistry.getColumnType(metaInfo);
                    })
            )
            .packageConfig(builder ->
                    builder.parent("com.heima.ocmcatmanagement") // 设置父包名
//                            .moduleName("system") // 设置父包模块名
                            .pathInfo(Collections.singletonMap(OutputFile.xml, "src/main/resources/mapper")) // 设置mapperXml生成路径
            )
            .strategyConfig(builder ->
                    builder.addInclude("role") // 设置需要生成的表名
                            .controllerBuilder().enableRestStyle()
                            .mapperBuilder().mapperAnnotation(org.apache.ibatis.annotations.Mapper.class)
//                            .addTablePrefix("t_", "c_") // 设置过滤表前
//                            .controllerBuilder().enableFileOverride()
//                            .mapperBuilder().enableFileOverride()
//                            .serviceBuilder().enableFileOverride()

            )
            .templateEngine(new FreemarkerTemplateEngine()) // 使用Freemarker引擎模板，默认的是Velocity引擎模板
            .execute();
}
}
