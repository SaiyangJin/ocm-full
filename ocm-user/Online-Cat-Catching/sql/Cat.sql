CREATE TABLE `cat` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '所属用户ID',
  `cat_id` varchar(50) NOT NULL COMMENT 'TheCatAPI返回的唯一ID，如 MjA4NDEyNw',
  `name` varchar(50) NOT NULL DEFAULT '无名氏' COMMENT '猫咪名字',
  `image_url` varchar(255) NOT NULL COMMENT '图片URL',
  `age` int NOT NULL DEFAULT '0' COMMENT '年龄（单位：月）',
  `favorability` int NOT NULL DEFAULT '0' COMMENT '好感度（0~100）',
  `favorability_level` varchar(20) NOT NULL DEFAULT '陌生' COMMENT '好感评级',
  `pet_count` int NOT NULL DEFAULT '0' COMMENT '摸摸次数',
  `walk_count` int NOT NULL DEFAULT '0' COMMENT '散步次数',
  `catch_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '抓到时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=533 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='猫咪表'

